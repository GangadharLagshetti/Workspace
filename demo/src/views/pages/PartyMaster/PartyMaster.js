import React, { useState } from 'react';
import { AppSidebar, AppFooter, AppHeader } from '../../../components/index';
import { CButton, CCard, CCardBody, CCardGroup, CCol, CContainer, CForm, CFormInput, CFormSelect, CRow, CInputGroup, CInputGroupText } from '@coreui/react';
import UserRightsChecker from '../UserRightsChecker';
const PartyMaster = () => {
    const [formData, setFormData] = useState({
        partyName: '',
        partyType: '',
        partyAddress: '',
        city: '',
        state: '',
        country: '',
        gstNo: '',
        panNo: '',
    });
    const [errorMessage, setErrorMessage] = useState('');

    const handleInputChange = (event) => {
        const { id, value } = event.target;
        setFormData({
        ...formData,
        [id]: value,
        });
    };

    const handleSubmit = async (event) => {
        event.preventDefault();
        const { partyName, partyType, partyAddress, city, state, country, gstNo, panNo } = formData;

        if (!partyName || !partyType || !partyAddress || !city || !state || !country || !gstNo || !panNo) {
        setErrorMessage('Please fill in all the fields.');
        return;
        }

        try {
        console.log('Party data submitted: ', formData);
        setErrorMessage('');
        setFormData({
            partyName: '',
            partyType: '',
            partyAddress: '',
            city: '',
            state: '',
            country: '',
            gstNo: '',
            panNo: '',
        });
        } catch (error) {
        setErrorMessage('There was an error submitting the form.');
        }
    };

    return (
    <UserRightsChecker requiredScreenRights={['PartyMaster']}>
        <div>
            <AppSidebar />
            <div className="wrapper d-flex flex-column min-vh-100">
            <AppHeader />
            <div className="body flex-grow-1">
                <CContainer>
                <CRow className="justify-content-center">
                    <CCol md={12}>
                    <CCardGroup>
                        <CCard className="p-4">
                        <CCardBody>
                            <CForm onSubmit={handleSubmit}>
                            <h1>Party Master</h1>
                            <p className="text-body-secondary">Enter Party Details</p>
                            {errorMessage && <p className="text-danger">{errorMessage}</p>}

                            {/* First Row */}
                            <CRow className="mb-3">
                                <CCol md={3}>
                                <CFormInput
                                    id="partyName"
                                    placeholder="Party Name"
                                    autoComplete="partyName"
                                    value={formData.partyName}
                                    onChange={handleInputChange}
                                />
                                </CCol>
                                <CCol md={3}>
                                <CFormSelect
                                    id="partyType"
                                    value={formData.partyType}
                                    onChange={handleInputChange}
                                >
                                    <option value="">Select Party Type</option>
                                    <option value="CHA">CHA</option>
                                    <option value="IMP">IMP</option>
                                    <option value="FRW">FRW</option>
                                    <option value="ACC">ACC</option>
                                </CFormSelect>
                                </CCol>
                                <CCol md={3}>
                                <CFormInput
                                    id="partyAddress"
                                    placeholder="Party Address"
                                    autoComplete="partyAddress"
                                    value={formData.partyAddress}
                                    onChange={handleInputChange}
                                />
                                </CCol>
                                <CCol md={3}>
                                <CFormInput
                                    id="city"
                                    placeholder="City"
                                    autoComplete="city"
                                    value={formData.city}
                                    onChange={handleInputChange}
                                />
                                </CCol>
                            </CRow>

                            {/* Second Row */}
                            <CRow className="mb-3">
                                <CCol md={3}>
                                <CFormInput
                                    id="state"
                                    placeholder="State"
                                    autoComplete="state"
                                    value={formData.state}
                                    onChange={handleInputChange}
                                />
                                </CCol>
                                <CCol md={3}>
                                <CFormInput
                                    id="country"
                                    placeholder="Country"
                                    autoComplete="country"
                                    value={formData.country}
                                    onChange={handleInputChange}
                                />
                                </CCol>
                                <CCol md={3}>
                                <CFormInput
                                    id="gstNo"
                                    placeholder="GST No"
                                    autoComplete="gstNo"
                                    value={formData.gstNo}
                                    onChange={handleInputChange}
                                />
                                </CCol>
                                <CCol md={3}>
                                <CFormInput
                                    id="panNo"
                                    placeholder="PAN No"
                                    autoComplete="panNo"
                                    value={formData.panNo}
                                    onChange={handleInputChange}
                                />
                                </CCol>
                            </CRow>

                            <CRow>
                                <CCol xs={12}>
                                <CButton type="submit" color="primary" className="px-4">
                                    Save
                                </CButton>
                                </CCol>
                            </CRow>
                            </CForm>
                        </CCardBody>
                        </CCard>
                    </CCardGroup>
                    </CCol>
                </CRow>
                </CContainer>
            </div>
            <AppFooter />
            </div>
        </div>
    </UserRightsChecker>
    );
};

export default PartyMaster;
