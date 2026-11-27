import sys
from PySide6.QtCore import Slot
from PySide6.QtWidgets import QApplication, QMainWindow, QPushButton


class Ventana(QMainWindow):
    def __init__(self):
        super().__init__()

        self.setWindowTitle("Pulsar y soltar")
        self.resize(400, 180)

        # Botón normal (no conmutable)
        self.boton = QPushButton("Pulsar")
        self.setCentralWidget(self.boton)

        # Una señal, un método
        self.boton.pressed.connect(self.al_presionar)
        self.boton.released.connect(self.al_liberar)

    @Slot()
    def al_presionar(self):
        self.boton.setText("Soltar")
        print("Botón presionado")

    @Slot()
    def al_liberar(self):
        self.boton.setText("Pulsar")
        print("Botón liberado")


if __name__ == "__main__":
    app = QApplication(sys.argv)
    ventana = Ventana()
    ventana.show()
    sys.exit(app.exec())