package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LocalPizza: ImageVector
    get() {
        if (_LocalPizza != null) {
            return _LocalPizza!!
        }
        _LocalPizza = ImageVector.Builder(
            name = "LocalPizza",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                lineTo(80f, 275f)
                quadTo(166f, 203f, 268f, 161.5f)
                quadTo(370f, 120f, 480f, 120f)
                quadTo(590f, 120f, 692f, 161.5f)
                quadTo(794f, 203f, 880f, 275f)
                lineTo(480f, 880f)
                close()
                moveTo(480f, 773f)
                lineTo(801f, 289f)
                quadTo(729f, 242f, 647.83f, 211f)
                quadTo(566.66f, 180f, 480f, 180f)
                quadTo(392.96f, 180f, 311.98f, 211f)
                quadTo(231f, 242f, 159f, 289f)
                lineTo(480f, 773f)
                close()
                moveTo(409f, 378.94f)
                quadTo(425f, 362.88f, 425f, 339.94f)
                quadTo(425f, 317f, 408.94f, 301f)
                quadTo(392.88f, 285f, 369.94f, 285f)
                quadTo(347f, 285f, 331f, 301.06f)
                quadTo(315f, 317.12f, 315f, 340.06f)
                quadTo(315f, 363f, 331.06f, 379f)
                quadTo(347.12f, 395f, 370.06f, 395f)
                quadTo(393f, 395f, 409f, 378.94f)
                close()
                moveTo(519f, 593.94f)
                quadTo(535f, 577.88f, 535f, 554.94f)
                quadTo(535f, 532f, 518.94f, 516f)
                quadTo(502.88f, 500f, 479.94f, 500f)
                quadTo(457f, 500f, 441f, 516.06f)
                quadTo(425f, 532.12f, 425f, 555.06f)
                quadTo(425f, 578f, 441.06f, 594f)
                quadTo(457.12f, 610f, 480.06f, 610f)
                quadTo(503f, 610f, 519f, 593.94f)
                close()
                moveTo(483f, 773f)
                close()
            }
        }.build()
        return _LocalPizza!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPizza: ImageVector? = null
