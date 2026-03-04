import React from 'react';
import { Container, Row, Col, Card, Form, Button } from 'react-bootstrap';

const UserForm = ({ userInfo, updateUser, deleteUser }) => {

  // 정보 수정 
  const onUpdate = (e) => {
    e.preventDefault();

    const form = e.target;
    const username = form.username.value;
    const password = form.password.value;
    const name = form.name.value;
    const email = form.email.value;
    console.log( username, password, name, email );

    updateUser( { username, password, name, email } );
  }

  return (
    <Container className='mt-4'>
      <Row className='justify-content-center'>
        <Col md={6}>
          <Card>
            <Card.Body>
              <Card.Title className='text-center mb-4'>회원정보</Card.Title>
              <Form onSubmit={ (e) => onUpdate(e) }>
                <Form.Group className='mb-3'>
                  <Form.Label>아이디</Form.Label>
                  <Form.Control type='text' name='username'
                    placeholder='아이디 입력'
                    autoComplete='username'
                    required
                    readOnly
                    defaultValue={ userInfo?.username }
                  />
                </Form.Group>
                <Form.Group className='mb-3'>
                  <Form.Label>비밀번호</Form.Label>
                  <Form.Control type='password' name='password'
                    placeholder='비밀번호 입력'
                    autoComplete='password'
                    required
                  />
                </Form.Group>
                {/* <Form.Group className='mb-3'>
                  <Form.Label>비밀번호 확인</Form.Label>
                  <Form.Control type='password' name='passwordConfirm'
                    placeholder='비밀번호 확인 입력'
                    onChange={handleChange}
                  />
                </Form.Group> */}
                <Form.Group className='mb-3'>
                  <Form.Label>이름</Form.Label>
                  <Form.Control type='text' name='name'
                    placeholder='이름 입력'
                    autoComplete='name'
                    required
                    defaultValue={ userInfo?.name }
                  />
                </Form.Group>                
                <Form.Group className='mb-3'>
                  <Form.Label>이메일</Form.Label>
                  <Form.Control type='email' name='email'
                    placeholder='이메일 입력'
                    autoComplete='email'
                    required
                    defaultValue={ userInfo?.email }
                  />
                </Form.Group>
                <div className='d-flex justify-content-center gap-2'>
                  <Button variant='success' type='submit'>정보수정</Button>
                  <Button variant='danger' type='submit'
                    onClick={ () => deleteUser( userInfo.username ) }
                  >회원 탈퇴</Button>
                </div>
              </Form>
            </Card.Body>
          </Card>
        </Col>
      </Row>
    </Container>    
  );
}

export default UserForm;