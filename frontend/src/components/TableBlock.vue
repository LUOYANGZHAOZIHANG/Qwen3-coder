<template>
  <div class="table-block">
    <table class="data-table">
      <thead>
        <tr>
          <th v-for="(header, index) in content.headers" :key="index">{{ header }}</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="(row, rowIndex) in content.rows" :key="rowIndex">
          <td v-for="(cell, cellIndex) in row" :key="cellIndex">{{ cell }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script>
export default {
  name: 'TableBlock',
  props: {
    content: {
      type: Object,
      required: true
    }
  }
}
</script>

<style scoped>
.table-block {
  overflow-x: auto;
}

.data-table {
  width: 100%;
  border-collapse: collapse;
  margin: 0;
  font-size: 0.9em;
  font-family: sans-serif;
  min-width: 400px;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 0 20px rgba(0, 0, 0, 0.15);
}

.data-table thead tr {
  background-color: #667eea;
  color: #ffffff;
  text-align: left;
}

.data-table th,
.data-table td {
  padding: 12px 15px;
  text-align: left;
  border-bottom: 1px solid #dddddd;
}

.data-table tbody tr {
  background-color: #f8f9fa;
}

.data-table tbody tr:nth-of-type(even) {
  background-color: #ffffff;
}

.data-table tbody tr:last-of-type {
  border-bottom: 2px solid #667eea;
}
</style>