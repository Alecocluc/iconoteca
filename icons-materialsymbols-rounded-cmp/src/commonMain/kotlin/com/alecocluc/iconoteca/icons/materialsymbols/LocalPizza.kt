package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LocalPizza: ImageVector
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
                moveTo(480f, 120f)
                quadTo(577f, 120f, 667f, 152f)
                quadTo(757f, 184f, 834f, 241f)
                quadTo(846f, 250f, 852.5f, 262.95f)
                quadTo(859f, 275.9f, 859f, 289.62f)
                quadTo(859f, 298f, 856.5f, 306.46f)
                quadTo(854f, 314.91f, 849f, 323f)
                lineTo(530f, 804f)
                quadTo(521f, 817.5f, 507.5f, 824.25f)
                quadTo(494f, 831f, 479.88f, 831f)
                quadTo(465.76f, 831f, 452.38f, 824.5f)
                quadTo(439f, 818f, 430f, 804f)
                lineTo(111f, 323f)
                quadTo(105.62f, 314.75f, 103.31f, 306.5f)
                quadTo(101f, 298.25f, 101f, 290f)
                quadTo(101f, 276.15f, 107.5f, 263.08f)
                quadTo(114f, 250f, 126f, 241f)
                quadTo(203f, 184f, 293f, 152f)
                quadTo(383f, 120f, 480f, 120f)
                close()
                moveTo(480f, 180f)
                quadTo(388f, 180f, 312f, 211.5f)
                quadTo(236f, 243f, 159f, 289f)
                lineTo(480f, 773f)
                lineTo(801f, 289f)
                quadTo(724f, 243f, 647.96f, 211.5f)
                quadTo(571.91f, 180f, 480f, 180f)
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
                moveTo(480f, 773f)
                close()
            }
        }.build()
        return _LocalPizza!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPizza: ImageVector? = null
