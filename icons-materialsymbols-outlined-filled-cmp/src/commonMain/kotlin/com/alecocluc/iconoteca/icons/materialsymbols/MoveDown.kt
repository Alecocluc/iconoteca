package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MoveDown: ImageVector
    get() {
        if (_MoveDown != null) {
            return _MoveDown!!
        }
        _MoveDown = ImageVector.Builder(
            name = "MoveDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 840f)
                lineTo(237f, 797f)
                lineTo(323f, 711f)
                quadTo(207f, 717f, 123.5f, 637.5f)
                quadTo(40f, 558f, 40f, 440f)
                quadTo(40f, 323f, 121.5f, 241.5f)
                quadTo(203f, 160f, 320f, 160f)
                lineTo(440f, 160f)
                lineTo(440f, 220f)
                lineTo(320f, 220f)
                quadTo(228f, 220f, 164f, 284f)
                quadTo(100f, 348f, 100f, 440f)
                quadTo(100f, 531f, 167f, 592.5f)
                quadTo(234f, 654f, 326f, 652f)
                lineTo(237f, 563f)
                lineTo(280f, 520f)
                lineTo(440f, 680f)
                lineTo(280f, 840f)
                close()
                moveTo(520f, 800f)
                lineTo(520f, 520f)
                lineTo(880f, 520f)
                lineTo(880f, 800f)
                lineTo(520f, 800f)
                close()
                moveTo(520f, 440f)
                lineTo(520f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 440f)
                lineTo(520f, 440f)
                close()
                moveTo(580f, 380f)
                lineTo(820f, 380f)
                lineTo(820f, 220f)
                lineTo(580f, 220f)
                lineTo(580f, 380f)
                close()
            }
        }.build()
        return _MoveDown!!
    }

@Suppress("ObjectPropertyName")
private var _MoveDown: ImageVector? = null
