# 软件构造实验2：四则运算出题程序

基于 Java 面向对象思想实现的四则运算自动出题程序。用户输入题目数量后，程序随机生成由三个操作数、两个运算符组成的合法算式，在控制台按每行 5 题格式化输出，并将结果导出为 CSV 文件；同时使用 JUnit 5 对核心运算逻辑进行单元测试。

## 一、实验目的

1. 熟悉面向对象软件构造技术
2. 掌握类的编写、基类与子类派生的方法
3. 熟练掌握 UML 类图设计工具
4. 运用功能单一原则、里氏替换原则和依赖倒转原则进行程序构造
5. 使用 JUnit 单元测试验证核心逻辑
6. 熟悉 Git 代码管理工具

## 二、实验任务

1. 在加减法基础上增加乘除法运算；参与运算的数据、三个数的中间结果与最终结果均为 (0, 100) 区间内的正整数
2. 题目输出数量与格式可设定，每行 5 列展示，并保存为 CSV（逗号分隔值）文件
3. 编写 JUnit 测试代码，覆盖核心功能
4. 将代码上传至远程代码仓库（GitHub / Gitee）

## 三、开发环境

- Java 8
- Maven
- JUnit Jupiter 5.9.2
- IntelliJ IDEA

## 四、项目结构

```
.
├── .gitignore
├── pom.xml
├── exercise.csv                  # 生成的题目文件
└── src
    ├── main
    │   └── java
    │       └── org
    │           └── example
    │               ├── Operator.java          # 运算抽象父类
    │               ├── Add.java               # 加法
    │               ├── Sub.java               # 减法
    │               ├── Mul.java               # 乘法
    │               ├── Div.java               # 除法
    │               ├── Question.java          # 题目实体
    │               ├── QuestionGenerator.java # 题目生成与合法性校验
    │               ├── CsvWriter.java         # CSV 写入工具
    │               └── Main.java              # 程序入口
    └── test
        └── java
            └── org
                └── example
                    └── OperatorTest.java      # JUnit 单元测试
```

## 五、面向对象设计

### 5.1 运算类继承体系

- `Operator`：抽象父类，声明抽象方法 `calculate(int a, int b)`，抽取所有运算的公共行为
- `Add` / `Sub` / `Mul` / `Div`：四个子类各自实现计算逻辑；`Div` 额外处理除零与非整除场景，抛出 `ArithmeticException`

调用方仅依赖抽象类型 `Operator`，运行时替换为具体子类，符合单一职责原则与里氏替换原则。

### 5.2 题目生成与合法性校验

`QuestionGenerator` 随机生成 1~99 的操作数与运算符，分步校验：

- 中间结果 `a op1 b` 必须满足 0 < mid < 100
- 最终结果 `mid op2 c` 必须满足 0 < ans < 100
- 除法出现除零或无法整除时捕获异常并跳过该题

不合法的组合直接丢弃并重新生成，保证输出题目全部满足约束。

### 5.3 其他类职责

- `Question`：题目实体，封装操作数、运算符、结果与表达式字符串
- `CsvWriter`：以 UTF-8 编码将题目按每行 5 题写入 CSV 文件
- `Main`：程序入口，负责读取用户输入（对非数字、非正数进行异常捕获与重试）、控制台输出与文件保存调度

## 六、运行方式

**运行主程序**：使用 IntelliJ IDEA 打开项目，执行 `src/main/java/org/example/Main.java`。

**运行单元测试**：

```bash
mvn test
```

或在 IDE 中运行 `OperatorTest`。

## 七、运行示例

控制台交互：

```
===== 四则运算出题程序 =====
请输入要生成的题目数量：30

生成题目：
46+24+5=75    72-42+29=59    80-45-25=10    2+88-83=7    56+30-65=21
...
✅ 题目已保存到 exercise.csv
```

生成的 `exercise.csv`：

```csv
46+24+5=75,72-42+29=59,80-45-25=10,2+88-83=7,56+30-65=21
69-16+14=67,51÷17+69=72,73-13+34=94,73*1+13=86,35-23÷3=4
```

## 八、单元测试

`OperatorTest` 共包含 6 个测试用例：

| 测试方法 | 验证内容 |
| --- | --- |
| testAdd | 加法：3 + 4 = 7 |
| testSub | 减法：5 - 3 = 2 |
| testMul | 乘法：3 × 4 = 12 |
| testDivNormal | 整除：6 ÷ 3 = 2 |
| testDivZero | 除数为 0 时抛出 ArithmeticException |
| testDivNotInt | 非整除时抛出 ArithmeticException |
