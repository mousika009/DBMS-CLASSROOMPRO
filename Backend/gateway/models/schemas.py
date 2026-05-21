from pydantic import BaseModel
# BASEMODEL is parent , SIGNINSCHEMA is child class
class SignupSchema(BaseModel):             # BaseModel is predefined class
    fullname: str
    phone: str
    email: str
    password: str
class SigninSchema(BaseModel):
    username: str
    password: str