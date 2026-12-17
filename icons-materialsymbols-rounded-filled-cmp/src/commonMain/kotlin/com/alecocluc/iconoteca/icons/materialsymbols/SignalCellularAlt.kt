package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SignalCellularAlt: ImageVector
    get() {
        if (_SignalCellularAlt != null) {
            return _SignalCellularAlt!!
        }
        _SignalCellularAlt = ImageVector.Builder(
            name = "SignalCellularAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214.5f, 785.42f)
                quadTo(200f, 770.83f, 200f, 750f)
                lineTo(200f, 610f)
                quadTo(200f, 589.17f, 214.62f, 574.58f)
                quadTo(229.24f, 560f, 250.12f, 560f)
                quadTo(271f, 560f, 285.5f, 574.58f)
                quadTo(300f, 589.17f, 300f, 610f)
                lineTo(300f, 750f)
                quadTo(300f, 770.83f, 285.38f, 785.42f)
                quadTo(270.76f, 800f, 249.88f, 800f)
                quadTo(229f, 800f, 214.5f, 785.42f)
                close()
                moveTo(464.5f, 785.42f)
                quadTo(450f, 770.83f, 450f, 750f)
                lineTo(450f, 410f)
                quadTo(450f, 389.17f, 464.62f, 374.58f)
                quadTo(479.24f, 360f, 500.12f, 360f)
                quadTo(521f, 360f, 535.5f, 374.58f)
                quadTo(550f, 389.17f, 550f, 410f)
                lineTo(550f, 750f)
                quadTo(550f, 770.83f, 535.38f, 785.42f)
                quadTo(520.76f, 800f, 499.88f, 800f)
                quadTo(479f, 800f, 464.5f, 785.42f)
                close()
                moveTo(714.5f, 785.42f)
                quadTo(700f, 770.83f, 700f, 750f)
                lineTo(700f, 210f)
                quadTo(700f, 189.17f, 714.62f, 174.58f)
                quadTo(729.24f, 160f, 750.12f, 160f)
                quadTo(771f, 160f, 785.5f, 174.58f)
                quadTo(800f, 189.17f, 800f, 210f)
                lineTo(800f, 750f)
                quadTo(800f, 770.83f, 785.38f, 785.42f)
                quadTo(770.76f, 800f, 749.88f, 800f)
                quadTo(729f, 800f, 714.5f, 785.42f)
                close()
            }
        }.build()
        return _SignalCellularAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularAlt: ImageVector? = null
