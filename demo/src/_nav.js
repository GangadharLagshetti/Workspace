import React from 'react';
import CIcon from '@coreui/icons-react';
import { cilSpeedometer, cilStar } from '@coreui/icons';
import { CNavGroup, CNavItem } from '@coreui/react';
import UserRightsChecker from './views/pages/UserRightsChecker'; // Utility for user rights checking

const checkUserRights = (requiredRights) => {
  // This function should return a boolean based on user rights.
  // For example, let's assume the user has 'admin' rights:
  const userRights = ['admin', 'editor']; // Simulating a user with admin rights
  return userRights.includes(requiredRights);
};
const _nav = [
  // Dashboard
  
  {
    component: CNavItem,
    name: 'Dashboard',
    to: '/',
    icon: <CIcon icon={cilSpeedometer} customClassName="nav-icon" />,
    badge: {
      color: 'info',
    },
  },

  // Securities
  {
    component: CNavGroup,
    name: 'Securities',
    icon: <CIcon icon={cilStar} customClassName="nav-icon" />,
    items: [
      {
        component: CNavItem,
        name: 'Login',
        to: '/login',
      },
      {
        component: CNavItem,
        name: 'Register',
        to: '/register',
      },
    ],
  },

  // Masters
  {
    component: CNavGroup,
    name: 'Masters',
    icon: <CIcon icon={cilStar} customClassName="nav-icon" />,
    items: [
      {
        component: CNavItem,
        name: 'Party Master',
        to: '/PartyMaster',
      },
    ],
  },
];

export default _nav;
