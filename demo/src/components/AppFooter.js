import React from 'react'
import { CFooter } from '@coreui/react'

const AppFooter = () => {
  return (
    <CFooter className="px-4">
      <div className="ms-auto">
        <span className="me-1">Powered by</span>
        <a href="https://www.linkedin.com/in/gangadhar-lagshetti-639647146/" target="_blank" rel="noopener noreferrer">
          Gangadhar Lagshetti
        </a>
        <span className="ms-1">&copy; 2025.</span>
      </div>
    </CFooter>
  )
}

export default React.memo(AppFooter)
