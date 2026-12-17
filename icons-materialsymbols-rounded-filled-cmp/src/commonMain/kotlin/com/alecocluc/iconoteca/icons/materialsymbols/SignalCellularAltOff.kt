package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SignalCellularAltOff: ImageVector
    get() {
        if (_SignalCellularAltOff != null) {
            return _SignalCellularAltOff!!
        }
        _SignalCellularAltOff = ImageVector.Builder(
            name = "SignalCellularAltOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(464.5f, 785.42f)
                quadTo(450f, 770.83f, 450f, 750f)
                lineTo(450f, 536f)
                lineTo(82f, 168f)
                quadTo(73f, 158.93f, 73f, 146.47f)
                quadTo(73f, 134f, 82.05f, 125f)
                quadTo(91.11f, 116f, 103.55f, 116f)
                quadTo(116f, 116f, 125f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 834.95f, 877f)
                quadTo(825.89f, 886f, 813.45f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                lineTo(550f, 636f)
                lineTo(550f, 750f)
                quadTo(550f, 770.83f, 535.38f, 785.42f)
                quadTo(520.76f, 800f, 499.88f, 800f)
                quadTo(479f, 800f, 464.5f, 785.42f)
                close()
                moveTo(750f, 643f)
                quadTo(731f, 643f, 715.5f, 630f)
                quadTo(700f, 617f, 700f, 593f)
                lineTo(700f, 210f)
                quadTo(700f, 189.17f, 714.62f, 174.58f)
                quadTo(729.24f, 160f, 750.12f, 160f)
                quadTo(771f, 160f, 785.5f, 174.58f)
                quadTo(800f, 189.17f, 800f, 210f)
                lineTo(800f, 594f)
                quadTo(800f, 620f, 784.5f, 631.5f)
                quadTo(769f, 643f, 750f, 643f)
                close()
                moveTo(285.5f, 574.58f)
                quadTo(300f, 589.17f, 300f, 610f)
                lineTo(300f, 750f)
                quadTo(300f, 770.83f, 285.38f, 785.42f)
                quadTo(270.76f, 800f, 249.88f, 800f)
                quadTo(229f, 800f, 214.5f, 785.42f)
                quadTo(200f, 770.83f, 200f, 750f)
                lineTo(200f, 610f)
                quadTo(200f, 589.17f, 214.62f, 574.58f)
                quadTo(229.24f, 560f, 250.12f, 560f)
                quadTo(271f, 560f, 285.5f, 574.58f)
                close()
            }
        }.build()
        return _SignalCellularAltOff!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularAltOff: ImageVector? = null
