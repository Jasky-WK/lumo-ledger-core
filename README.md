# lumo-ledger-core

从 Lumo 记账 App 抽出的**纯 JVM 账务核心库**——金额与日期处理、账务口径规则。零 Android / Room / Compose 依赖，可被任何 Kotlin/JVM 项目引用。

## 为什么会有这个库

记账 App 里最容易出错的不是界面，而是「同一笔账在不同页面显示不同数」。Lumo 曾把「实计金额」写了三份，其中一份漏了互转/借贷按原额的分支，埋下错账隐患。本库把账务口径收成**唯一真源**，宿主 App 只做「领域对象 → 字段」的适配。

## 引入

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositories { maven { url = uri("https://jitpack.io") } }
}

// build.gradle.kts
dependencies {
    implementation("com.github.Jasky-WK:lumo-ledger-core:1.0.0")
}
```

## 能做什么

### Money —— 金额（一律用「分」存储，避免浮点误差）

```kotlin
import com.qingjizhang.ledger.Money

Money.text(123456)      // "1,234.56"
Money.withSymbol(123456) // "¥1,234.56"
Money.signed(-100)      // "-1.00"
Money.short(1300000)    // "1.3万"
Money.parse("1,234.56") // 123456L，非法输入返回 null
```

### DateFmt —— 日期区间

```kotlin
import com.qingjizhang.ledger.DateFmt

val anchor = LocalDate.of(2026, 12, 21)
DateFmt.monthKey(toMillis(anchor))  // "2026-12"
DateFmt.monthRange(anchor)          // 该月 [起点, 下月起点)
DateFmt.dayRange(anchor)            // 当天 [起点, 次日起点)
DateFmt.friendly(millis)            // "今天 15:45" / "昨天 09:19"
```

### LedgerRules —— 账务口径唯一真源

```kotlin
import com.qingjizhang.ledger.LedgerRules

// 实计金额 = 金额 − 退款 − 优惠 + 手续费，下限 0；互转/借贷按原额
LedgerRules.effectiveCents(
    isIncomeExpense = true,
    amountCents = 10000, refundCents = 1000,
    discountCents = 500, feeCents = 200
) // 8700

// 统计 / 预算口径
LedgerRules.countsInStats(isExpense = true, isIncome = false, excludeFromStats = false) // true
LedgerRules.countsInBudget(isExpense = true, excludeFromBudget = false) // true
```

## 构建与测试

```bash
./gradlew test          # JVM 单测（Money 2 项 + LedgerRules 5 项）
./gradlew publishToMavenLocal
```

## License

AGPL-3.0（与 Lumo 主项目一致）。见 [LICENSE](LICENSE)。Copyright (C) 2026 悲伤的乔治。
