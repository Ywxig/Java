    class Creature {
        int age;

        Creature() {
            age = 0;
        }

        Creature(int age) {
            this.age = age;
        }

        void print() {
            // print
        }
    }

    class Human extends Creature implements Holiday {
        byte IQ;

        Human() {
            super(); //обязательно первой сточкой
            IQ = 0;
        }

        Human(int age ,byte IQ) {
            super(age);
            this.IQ = IQ;
        }

        void print() {
            super.print();
            // print IQ
        }

        void pay() {
        }
    }

    class Main {
        void main() {
            Human Java = new Human();
            Creture Boris = new Human();

            Boris print(); // human's print
            Boris pay(); // creature didn't have pay
            (Human)Boris.pay; // human's pay -приведение типов объектов
        }
    }
