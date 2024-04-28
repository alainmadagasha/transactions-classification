import logo from './logo.svg';
import './App.css';
import React, { useState } from 'react';

function App() {
  const [transactions, setTransactions] = useState([]);
  const [startDate, setStartDate] = useState('');
  const [endDate, setEndDate] = useState('');

  const fetchTransactions = () => {
    fetch(`/transactions?startDate=${startDate}&endDate=${endDate}`)
      .then(response => response.json())
      .then(data => setTransactions(data))
      .catch(error => console.error('Error fetching data: ', error));
  };

  return (
    <div className="App">
      <header className="App-header">
        <h1>Transaction Viewer</h1>
        <div className="input-group">
          <label>
            Start Date:
            <input
              type="date"
              value={startDate}
              onChange={e => setStartDate(e.target.value)}
            />
          </label>
          <label>
            End Date:
            <input
              type="date"
              value={endDate}
              onChange={e => setEndDate(e.target.value)}
            />
          </label>
          <button onClick={fetchTransactions}>Fetch Transactions</button>
        </div>
        <table>
          <thead>
            <tr>
              <th>Date</th>
              <th>Recipient ID</th>
              <th>Description</th>
              <th>Amount</th>
              <th>Classification</th>
            </tr>
          </thead>
          <tbody>
            {transactions.map((transaction, index) => (
              <tr key={index}>
                <td>{transaction.date}</td>
                <td>{transaction.recipientId}</td>
                <td>{transaction.description}</td>
                <td>{transaction.amount}</td>
                <td>{transaction.classification}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </header>
    </div>
  );
}

export default App;
