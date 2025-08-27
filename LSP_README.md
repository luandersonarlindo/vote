# Implementação do Princípio de Substituição de Liskov (LSP)

## O que é o Princípio de Substituição de Liskov?

O Princípio de Substituição de Liskov (LSP) é um dos cinco princípios SOLID da programação orientada a objetos. Ele foi formulado por Barbara Liskov em 1987 e define que:

> "Se S é um subtipo de T, então objetos do tipo T podem ser substituídos por objetos do tipo S sem alterar nenhuma das propriedades desejáveis do programa."

Em outras palavras, classes derivadas devem ser substituíveis por suas classes base sem afetar o comportamento do programa.

## Implementação neste projeto

Nesta implementação, aplicamos o Princípio de Substituição de Liskov da seguinte maneira:

1. **Criação de classes base abstratas:**
   - `BaseEntity`: Classe base para todas as entidades do sistema.
   - `BaseService<T, ID>`: Interface genérica para serviços.
   - `BaseServiceImpl<T, ID, R>`: Implementação base para serviços com comportamentos comuns.

2. **Hierarquia de serviços:**
   - `AssociateService` estende `BaseService<Associate, Long>`
   - `AssociateServiceImpl` estende `BaseServiceImpl<Associate, Long, AssociateRepository>`

3. **Comportamentos consistentes:**
   - Os métodos nas classes base são implementados de forma que as subclasses possam ser usadas sem conhecer detalhes específicos.
   - Métodos adicionais nas subclasses não quebram o contrato das classes base.

4. **Consistência de tipos:**
   - O tipo de ID agora é consistente (Long), evitando conversões potencialmente problemáticas em diferentes partes do código.

## Benefícios obtidos

1. **Reuso de código:** Comportamentos comuns entre serviços estão implementados na classe base.
2. **Manutenção simplificada:** Alterações nos comportamentos comuns são feitas em um único local.
3. **Consistência:** Todos os serviços seguem o mesmo padrão.
4. **Extensibilidade:** Novos serviços podem ser criados facilmente estendendo as classes base.
5. **Polimorfismo seguro:** É possível tratar diferentes serviços de forma polimórfica sem problemas.
