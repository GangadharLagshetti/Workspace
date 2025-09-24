import React from 'react';
import { AppContent, AppSidebar, AppFooter, AppHeader } from '../components/index';
import UserRightsChecker from '../views/pages/UserRightsChecker';
const DefaultLayout = () => {
  return (
    <UserRightsChecker requiredScreenRights={['DefaultLayout']}>
      <div>
        <AppSidebar />
        <div className="wrapper d-flex flex-column min-vh-100">
          <AppHeader />
          <div className="body flex-grow-1">
            <AppContent />
          </div>
          <AppFooter />
        </div>
      </div>
    </UserRightsChecker>
  );
};

export default DefaultLayout;
