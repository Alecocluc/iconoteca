package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PinEnd: ImageVector
    get() {
        if (_PinEnd != null) {
            return _PinEnd!!
        }
        _PinEnd = ImageVector.Builder(
            name = "PinEnd",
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
                lineTo(880f, 520f)
                lineTo(820f, 520f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(600f, 740f)
                lineTo(600f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(565f, 568f)
                lineTo(420f, 423f)
                lineTo(420f, 526f)
                lineTo(360f, 526f)
                lineTo(360f, 320f)
                lineTo(566f, 320f)
                lineTo(566f, 380f)
                lineTo(462f, 380f)
                lineTo(607f, 525f)
                lineTo(565f, 568f)
                close()
                moveTo(770f, 800f)
                quadTo(725f, 800f, 692.5f, 767.5f)
                quadTo(660f, 735f, 660f, 689.5f)
                quadTo(660f, 644f, 692.5f, 612f)
                quadTo(725f, 580f, 770.5f, 580f)
                quadTo(816f, 580f, 848f, 612.08f)
                quadTo(880f, 644.17f, 880f, 690f)
                quadTo(880f, 735f, 847.92f, 767.5f)
                quadTo(815.83f, 800f, 770f, 800f)
                close()
            }
        }.build()
        return _PinEnd!!
    }

@Suppress("ObjectPropertyName")
private var _PinEnd: ImageVector? = null
