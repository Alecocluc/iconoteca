package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TwoPager: ImageVector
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
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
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
