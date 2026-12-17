package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TwoPagerStore: ImageVector
    get() {
        if (_TwoPagerStore != null) {
            return _TwoPagerStore!!
        }
        _TwoPagerStore = ImageVector.Builder(
            name = "TwoPagerStore",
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
                lineTo(880f, 480f)
                lineTo(820f, 480f)
                lineTo(820f, 220f)
                lineTo(510f, 220f)
                lineTo(510f, 469f)
                lineTo(450f, 469f)
                lineTo(450f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(450f, 740f)
                lineTo(450f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(580f, 880f)
                lineTo(580f, 710f)
                lineTo(640f, 710f)
                lineTo(640f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 710f)
                lineTo(880f, 710f)
                lineTo(880f, 880f)
                lineTo(580f, 880f)
                close()
                moveTo(533f, 720f)
                lineTo(569f, 540f)
                lineTo(891f, 540f)
                lineTo(927f, 720f)
                lineTo(533f, 720f)
                close()
                moveTo(607f, 660f)
                lineTo(853f, 660f)
                lineTo(841f, 600f)
                lineTo(619f, 600f)
                lineTo(607f, 660f)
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
                moveTo(560f, 385f)
                lineTo(560f, 325f)
                lineTo(770f, 325f)
                lineTo(770f, 385f)
                lineTo(560f, 385f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _TwoPagerStore!!
    }

@Suppress("ObjectPropertyName")
private var _TwoPagerStore: ImageVector? = null
