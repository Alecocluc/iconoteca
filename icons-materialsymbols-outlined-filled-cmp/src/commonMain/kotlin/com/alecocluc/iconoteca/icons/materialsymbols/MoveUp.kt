package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MoveUp: ImageVector
    get() {
        if (_MoveUp != null) {
            return _MoveUp!!
        }
        _MoveUp = ImageVector.Builder(
            name = "MoveUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 800f)
                quadTo(203f, 800f, 121.5f, 718.5f)
                quadTo(40f, 637f, 40f, 520f)
                quadTo(40f, 402f, 123.5f, 322.5f)
                quadTo(207f, 243f, 323f, 249f)
                lineTo(237f, 163f)
                lineTo(280f, 120f)
                lineTo(440f, 280f)
                lineTo(280f, 440f)
                lineTo(237f, 397f)
                lineTo(326f, 308f)
                quadTo(234f, 306f, 167f, 367.5f)
                quadTo(100f, 429f, 100f, 520f)
                quadTo(100f, 612f, 164f, 676f)
                quadTo(228f, 740f, 320f, 740f)
                lineTo(440f, 740f)
                lineTo(440f, 800f)
                lineTo(320f, 800f)
                close()
                moveTo(520f, 440f)
                lineTo(520f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 440f)
                lineTo(520f, 440f)
                close()
                moveTo(520f, 800f)
                lineTo(520f, 520f)
                lineTo(880f, 520f)
                lineTo(880f, 800f)
                lineTo(520f, 800f)
                close()
                moveTo(580f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 580f)
                lineTo(580f, 580f)
                lineTo(580f, 740f)
                close()
            }
        }.build()
        return _MoveUp!!
    }

@Suppress("ObjectPropertyName")
private var _MoveUp: ImageVector? = null
