import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import {
  CButton,
  CCard,
  CCardBody,
  CCol,
  CContainer,
  CForm,
  CFormInput,
  CInputGroup,
  CInputGroupText,
  CRow,
} from '@coreui/react';
import CIcon from '@coreui/icons-react';
import { cilLockLocked, cilUser } from '@coreui/icons';

const Register = () => {
  const [formData, setFormData] = useState({
    username: '',
    userEmailId: '',
    password: '',
    confirmPassword: '',
    branchId: '1', // Default or required branchId
    companyId: '1', // Default or required companyId
  });
  const [errorMessage, setErrorMessage] = useState('');
  const navigate = useNavigate();

  const handleInputChange = (event) => {
    const { id, value } = event.target;
    setFormData({
      ...formData,
      [id]: value,
    });
  };

  const handleSubmit = async (event) => {
    event.preventDefault();
    const { username, userEmailId, password, confirmPassword, branchId, companyId } = formData;

    // Validation
    if (!username || !userEmailId || !password || !confirmPassword) {
      setErrorMessage('Please fill in all fields.');
      return;
    }
    if (password !== confirmPassword) {
      setErrorMessage('Passwords do not match.');
      return;
    }

    try {
      // Call the registration API
      const API_URL = import.meta.env.VITE_API_URL || "http://localhost:8085";
      const response = await fetch(`${API_URL}/auth/register`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({ username, userEmailId, password, branchId, companyId }),
      });

      if (response.ok) {
        setErrorMessage('Registration succesfull');
        navigate('/login', { replace: true }); // Navigate to login page after successful registration
      } else {
        const error = await response.text();
        throw new Error(`Registration failed: ${error}`);
      }
    } catch (error) {
      setErrorMessage(error.message);
    }
  };

  return (
    <div className="bg-body-tertiary min-vh-100 d-flex flex-row align-items-center">
      <CContainer>
        <CRow className="justify-content-center">
          <CCol md={9} lg={7} xl={6}>
            <CCard className="mx-4">
              <CCardBody className="p-4">
                <CForm onSubmit={handleSubmit}>
                  <h1>Register</h1>
                  <p className="text-body-secondary">Create your account</p>
                  {errorMessage && <p className="text-danger">{errorMessage}</p>}
                  <CInputGroup className="mb-3">
                    <CInputGroupText>
                      <CIcon icon={cilUser} />
                    </CInputGroupText>
                    <CFormInput
                      id="username"
                      placeholder="Username"
                      autoComplete="username"
                      onChange={handleInputChange}
                    />
                  </CInputGroup>
                  <CInputGroup className="mb-3">
                    <CInputGroupText>@</CInputGroupText>
                    <CFormInput
                      id="userEmailId"
                      placeholder="Email"
                      autoComplete="email"
                      onChange={handleInputChange}
                    />
                  </CInputGroup>
                  <CInputGroup className="mb-3">
                    <CInputGroupText>
                      <CIcon icon={cilLockLocked} />
                    </CInputGroupText>
                    <CFormInput
                      type="password"
                      id="password"
                      placeholder="Password"
                      autoComplete="new-password"
                      onChange={handleInputChange}
                    />
                  </CInputGroup>
                  <CInputGroup className="mb-4">
                    <CInputGroupText>
                      <CIcon icon={cilLockLocked} />
                    </CInputGroupText>
                    <CFormInput
                      type="password"
                      id="confirmPassword"
                      placeholder="Repeat password"
                      autoComplete="new-password"
                      onChange={handleInputChange}
                    />
                  </CInputGroup>
                  {/* Hidden Fields */}
                  <input type="hidden" id="branchId" value={formData.branchId} />
                  <input type="hidden" id="companyId" value={formData.companyId} />
                  <div className="d-grid">
                    <CButton type="submit" color="success">
                      Create Account
                    </CButton>
                  </div>
                </CForm>
              </CCardBody>
            </CCard>
          </CCol>
        </CRow>
      </CContainer>
    </div>
  );
};

export default Register;
