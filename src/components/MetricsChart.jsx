
import {
  BarChart,
  Bar,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip,
  ResponsiveContainer
} from 'recharts';

const chartData = [
  { language: 'Python', time: 0.42 },
  { language: 'Java', time: 0.65 },
  { language: 'JavaScript', time: 0.31 },
  { language: 'C', time: 0.25 }
];

function MetricsChart() {
  return (
    <section className="chart-section">
      <div className="chart-heading">
        <h2>Language Performance Comparison</h2>
        <p>Compare average execution time across languages</p>
      </div>

      <div className="chart-container">
        <ResponsiveContainer width="100%" height={300}>
          <BarChart data={chartData}>
            <CartesianGrid strokeDasharray="3 3" stroke="#303b59" />
            <XAxis dataKey="language" stroke="#aab6d0" />
            <YAxis stroke="#aab6d0" />
            <Tooltip
  contentStyle={{
    backgroundColor: '#151f38',
    border: '1px solid #806aff',
    borderRadius: '8px',
    color: '#ffffff'
  }}
  labelStyle={{ color: '#ffffff' }}
  itemStyle={{ color: '#a78bfa' }}
/>
            <Bar dataKey="time" fill="#806aff" radius={[6, 6, 0, 0]} />
          </BarChart>
        </ResponsiveContainer>
      </div>
    </section>
  );
}

export default MetricsChart;
