package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TwoPager: ImageVector
    get() {
        if (_TwoPager != null) {
            return _TwoPager!!
        }
        _TwoPager = ImageVector.Builder(
            name = "TwoPager",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(450f, 740f)
                lineTo(450f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(510f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(510f, 220f)
                lineTo(510f, 740f)
                close()
                moveTo(190f, 643f)
                lineTo(400f, 643f)
                lineTo(400f, 583f)
                lineTo(190f, 583f)
                lineTo(190f, 643f)
                close()
                moveTo(190f, 514f)
                lineTo(400f, 514f)
                lineTo(400f, 454f)
                lineTo(190f, 454f)
                lineTo(190f, 514f)
                close()
                moveTo(190f, 385f)
                lineTo(400f, 385f)
                lineTo(400f, 325f)
                lineTo(190f, 325f)
                lineTo(190f, 385f)
                close()
                moveTo(560f, 643f)
                lineTo(770f, 643f)
                lineTo(770f, 583f)
                lineTo(560f, 583f)
                lineTo(560f, 643f)
                close()
                moveTo(560f, 514f)
                lineTo(770f, 514f)
                lineTo(770f, 454f)
                lineTo(560f, 454f)
                lineTo(560f, 514f)
                close()
                moveTo(560f, 385f)
                lineTo(770f, 385f)
                lineTo(770f, 325f)
                lineTo(560f, 325f)
                lineTo(560f, 385f)
                close()
                moveTo(450f, 740f)
                lineTo(450f, 220f)
                lineTo(450f, 740f)
                close()
            }
        }.build()
        return _TwoPager!!
    }

@Suppress("ObjectPropertyName")
private var _TwoPager: ImageVector? = null
