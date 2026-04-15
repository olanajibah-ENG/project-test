from .base_model import BaseModel

class Product(BaseModel):
    def __init__(self, id: int, name: str, price: float):
        super().__init__(id)
        self.name = name
        self.price = price

    def get_details(self) -> str:
        return f"{self.name}: {self.price}$"
