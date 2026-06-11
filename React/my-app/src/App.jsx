import React, { useState } from 'react';

export default function DoublingCounter() {
  // It's important to start the counter at 1 (or higher), 
  // because doubling 0 will always result in 0.
  const [counterValue, setCounterValue] = useState(10);
  const [clickCount, setClickCount] = useState(0);

  const handleClick = () => {
    const newClickCount = clickCount + 1;
    setClickCount(newClickCount);

    // Update the counter value only on every 3rd click
    if (newClickCount % 3 === 0) {
      setCounterValue(prevValue => prevValue * 2);
    }
  };

  return (
    <div style={{ padding: '20px', fontFamily: 'sans-serif' }}>
      <h2>Counter Value: {counterValue}</h2>
      <p>Total Clicks: {clickCount}</p>
      <button onClick={handleClick}>
        Click me
      </button>
    </div>
  );
}
