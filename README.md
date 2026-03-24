# Java 排序算法实现

本项目包含 Java 实现的经典排序算法及完整的单元测试。

## 📦 项目结构

```
java-sorts/
├── src/
│   ├── main/java/com/example/sorts/
│   │   └── BubbleSort.java          # 冒泡排序实现
│   └── test/java/com/example/sorts/
│       └── BubbleSortTest.java      # 单元测试
├── pom.xml                          # Maven 配置
└── README.md                        # 本文件
```

## 🚀 快速开始

### 前置要求

- Java 17+
- Maven 3.6+

### 编译项目

```bash
cd java-sorts
mvn clean compile
```

### 运行测试

```bash
mvn test
```

### 运行测试并查看覆盖率

```bash
mvn clean test jacoco:report
```

## 📊 算法性能

### 冒泡排序 (Bubble Sort)

| 指标 | 复杂度 |
|------|--------|
| 最好时间复杂度 | O(n) |
| 平均时间复杂度 | O(n²) |
| 最坏时间复杂度 | O(n²) |
| 空间复杂度 | O(1) |
| 稳定性 | 稳定 |

## ✅ 测试覆盖

- ✅ 普通数组排序
- ✅ 已排序数组
- ✅ 逆序数组
- ✅ 包含重复元素的数组
- ✅ 空数组
- ✅ null 数组
- ✅ 单元素数组
- ✅ 包含负数的数组
- ✅ 降序排序
- ✅ 大数组排序 (1000 个元素)
- ✅ 排序稳定性验证

## 📝 算法原理

冒泡排序通过重复地走访过要排序的元素列，依次比较两个相邻的元素，如果顺序错误就把他们交换过来。

**步骤：**
1. 比较相邻的元素，如果第一个比第二个大，就交换它们
2. 对每一对相邻元素做同样的工作，从开始第一对到结尾的最后一对
3. 这步做完后，最后的元素会是最大的数
4. 针对所有的元素重复以上的步骤，除了最后一个
5. 持续每次对越来越少的元素重复上面的步骤，直到没有任何一对数字需要比较

## 🛠️ 开发

### 添加新排序算法

1. 在 `src/main/java/com/example/sorts/` 创建新的排序算法类
2. 在 `src/test/java/com/example/sorts/` 创建对应的测试类
3. 运行 `mvn test` 确保所有测试通过

## 📄 许可证

MIT License

## 👥 作者

Created by Raul with OpenClaw AI Assistant 🦞
