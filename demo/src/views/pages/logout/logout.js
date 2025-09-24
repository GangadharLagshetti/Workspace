import React, { useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { CButton } from '@coreui/react';

const logout = () => {
  const navigate = useNavigate();

  useEffect(() => {
    // Clear the user data from local storage
    localStorage.removeItem('user');

    // Redirect the user to the login page
  }, [navigate]);

  return (
    <div className="text-center">
      <h1>You have been logged out</h1>
      <p>"Click the button below to redirect to the login page."</p>
      {/* Optionally, you can add a button to navigate manually */}
      <CButton color="primary" onClick={() => navigate('/login')}>
        Go to Login
      </CButton>
    </div>
  );
};

export default logout;
