<template>
  <div class="seat-picker-container">
    <div class="header">
      <h3>員工換位管理系統</h3>
      <div class="status-legend">
        <div class="legend-item"><span class="box gray"></span>空位</div>
        <div class="legend-item"><span class="box red"></span>已佔用</div>
        <div class="legend-item"><span class="box green"></span>新選擇</div>
      </div>
    </div>

    <div v-for="(floorSeats, floorNo) in groupedSeats" :key="floorNo" class="floor-section">
      <h4 class="floor-title">{{ floorNo }} 樓座位區</h4>
      <div class="seat-grid">
        <div 
          v-for="seat in floorSeats" 
          :key="seat.floorSeatSeq"
          class="seat-item"
          :class="getSeatClass(seat)"
          @click="handleSeatClick(seat)"
        >
          <div class="seat-info">座位 {{ seat.seatNo }}</div>
          <div v-if="seat.empId" class="emp-tag">[員編:{{ seat.empId }}]</div>
        </div>
      </div>
    </div>

    <div class="control-panel">
      <div class="select-box">
        <label>選擇換位員工：</label>
        <select v-model="selectedEmpId" @change="tempSelectedSeatSeq = null">
          <option value="">-- 請選擇員工 --</option>
          <option v-for="id in employeePool" :key="id" :value="id">{{ id }}</option>
        </select>
      </div>

      <div class="actions">
        <span v-if="tempSelectedSeatSeq" class="selection-tip">已選擇座位: {{ tempSelectedSeatSeq }}</span>
        <button class="btn-cancel" @click="cancelSelection">重設</button>
        <button 
          class="btn-confirm" 
          :disabled="!tempSelectedSeatSeq || !selectedEmpId" 
          @click="confirmUpdate"
        >
        </button>
      </div>
    </div>
  </div>
</template>

<script>
import axios from 'axios';

const API_BASE = 'http://localhost:8081/api/seats';

export default {
  data() {
    return {
      selectedEmpId: '',
      tempSelectedSeatSeq: null,
      employeePool: [],
      seats: []
    };
  },
  computed: {
    groupedSeats() {
      const groups = {};
      const sorted = [...this.seats].sort((a, b) => a.floorSeatSeq - b.floorSeatSeq);
      sorted.forEach(seat => {
        if (!groups[seat.floorNo]) groups[seat.floorNo] = [];
        groups[seat.floorNo].push(seat);
      });
      return groups;
    }
  },
  methods: {
    async initData() {
      try {
        const [seatRes, empRes] = await Promise.all([
          axios.get(`${API_BASE}/status`),
          axios.get(`${API_BASE}/employees`)
        ]);
        this.seats = seatRes.data;
        this.employeePool = empRes.data;
      } catch (error) {
        console.error("API Error:", error);
      }
    },
    getSeatClass(seat) {
      if (seat.floorSeatSeq === this.tempSelectedSeatSeq) return 'is-new-selection';
      if (this.selectedEmpId && seat.empId === this.selectedEmpId) return 'is-old-occupied';
      return seat.empId ? 'is-occupied' : 'is-available';
    },
    handleSeatClick(seat) {
      if (seat.empId) {
        if (this.selectedEmpId && seat.empId === this.selectedEmpId) {
          this.tempSelectedSeatSeq = null;
        } else if (confirm(`是否將此位置(員編:${seat.empId})清除為空位？`)) {
          this.clearSeat(seat.floorSeatSeq);
        }
        return;
      }
      if (!this.selectedEmpId) {
        alert('請先選擇員工！');
        return;
      }
      this.tempSelectedSeatSeq = seat.floorSeatSeq;
    },
    async clearSeat(seq) {
      await axios.post(`${API_BASE}/clearSeat`, { seatSeq: seq });
      this.initData();
    },
    async confirmUpdate() {
      await axios.post(`${API_BASE}/update`, { 
        empId: this.selectedEmpId, 
        seatSeq: this.tempSelectedSeatSeq 
      });
      alert("更新成功");
      this.cancelSelection();
      this.initData();
    },
    cancelSelection() {
      this.tempSelectedSeatSeq = null;
      this.selectedEmpId = '';
    }
  },
  created() {
    this.initData();
  }
};
</script>

<style scoped>
.seat-picker-container { padding: 20px; padding-bottom: 100px; background: #f4f7f9; min-height: 100vh; }
.header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
.status-legend { display: flex; gap: 15px; }
.box { width: 14px; height: 14px; display: inline-block; margin-right: 5px; border-radius: 2px; }
.gray { background: #ddd; } .red { background: #ff4d4f; } .green { background: #52c41a; }

.floor-section { background: white; padding: 20px; border-radius: 8px; margin-bottom: 30px; box-shadow: 0 2px 4px rgba(0,0,0,0.05); }
.floor-title { color: #003a8c; border-left: 4px solid #003a8c; padding-left: 10px; margin-bottom: 20px; }

.seat-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(100px, 1fr)); gap: 12px; }
.seat-item { height: 70px; border-radius: 4px; display: flex; flex-direction: column; justify-content: center; align-items: center; cursor: pointer; transition: 0.2s; font-size: 13px; }

.is-available { background: #f0f0f0; border: 1px solid #d9d9d9; color: #888; }
.is-occupied { background: #ff4d4f; color: white; }
.is-old-occupied { background: #ff4d4f; color: white; border: 3px solid #333; }
.is-new-selection { background: #52c41a; color: white; animation: blink 1s infinite; }

@keyframes blink { 50% { opacity: 0.6; } }

.control-panel { position: fixed; bottom: 0; left: 0; right: 0; background: white; padding: 15px 40px; border-top: 1px solid #ddd; display: flex; justify-content: space-between; align-items: center; box-shadow: 0 -2px 10px rgba(0,0,0,0.1); }
.btn-confirm { background: #003a8c; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; }
.btn-confirm:disabled { background: #ccc; }
.btn-cancel { background: white; border: 1px solid #ccc; padding: 10px 20px; border-radius: 4px; margin-right: 10px; cursor: pointer; }
.selection-tip { margin-right: 15px; color: #52c41a; font-weight: bold; }
</style>
