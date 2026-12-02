package src;

class Main {

}

{
    Human party[] = new Human[6];
    for(int i=0; i<party.length; i+=2)
    {
        party[i]=new Man();
        party[i+1]=new Woman();
    }
    for(int i=0; i<party.length; i++)
    {
void print()
 System.out.println("Human " + i + ":");
        party[i].print();
    }
}
Human Vasea = new Man();
Vasea.print();
((Man)Vasea).drive();
Human Sveta = new Woman();
Sveta.print();
((Woman)Sveta).cook();

for(int i=0; i<party.length; i++)
{
    if(party[i] instanceof Woman)
    {
        ((Woman)party[i]).makeUp();
    }
    if(party[i] instanceof Man)
    {
        ((Man)party[i]).drive();
    }
}


