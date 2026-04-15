from abc import ABC

class BaseModel(ABC):
    def __init__(self, id: int):
        self.id = id
        self.created_at = "2024-01-01"
