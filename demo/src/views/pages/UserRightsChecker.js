import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { jwtDecode } from 'jwt-decode';

const UserRightsChecker = ({ requiredScreenRights = [], children }) => {
  const navigate = useNavigate();
  const [hasAccess, setHasAccess] = useState(false);

  useEffect(() => {
    const checkToken = () => {
      try {
        const token = localStorage.getItem('user');
        if (!token) {
          console.log('No token found, redirecting to login.');
          navigate('/login');
          return;
        }

        const decodedToken = jwtDecode(token);
        const currentTime = Date.now() / 1000;

        if (decodedToken.exp < currentTime) {
          console.log('Token expired, redirecting to login.');
          localStorage.removeItem('user');
          navigate('/login');
          return;
        }

        // Ensure screenRights is a valid array before using it
        const userScreenRights = Array.isArray(decodedToken.screenRights)
          ? decodedToken.screenRights
          : [];

        if (userScreenRights.length === 0) {
          console.error('Invalid or missing screenRights in the token.');
          navigate('/login');
          return;
        }

        // Ensure requiredScreenRights is a valid array and check rights
        const hasRequiredRights = requiredScreenRights.every(screenRight =>
          userScreenRights.includes(screenRight)
        );

        if (!hasRequiredRights) {
          console.log('User does not have required screen rights.');
          navigate('/login');
          return;
        }

        setHasAccess(true);
      } catch (error) {
        console.error('Invalid token or decoding error:', error);
        navigate('/login');
      }
    };

    checkToken();
  }, [navigate, requiredScreenRights]);

  if (!hasAccess) {
    return null; // Render nothing or a loading spinner
  }

  return <>{children}</>;
};

export default UserRightsChecker;
