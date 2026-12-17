package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Camping: ImageVector
    get() {
        if (_Camping != null) {
            return _Camping!!
        }
        _Camping = ImageVector.Builder(
            name = "Camping",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 697f)
                lineTo(443f, 206f)
                lineTo(376f, 116f)
                lineTo(425f, 81f)
                lineTo(480f, 156f)
                lineTo(536f, 81f)
                lineTo(584f, 116f)
                lineTo(518f, 206f)
                lineTo(880f, 697f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(480f, 257f)
                lineTo(140f, 717f)
                lineTo(140f, 820f)
                lineTo(285f, 820f)
                lineTo(480f, 547f)
                lineTo(675f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 717f)
                lineTo(480f, 257f)
                close()
                moveTo(359f, 820f)
                lineTo(601f, 820f)
                lineTo(480f, 650f)
                lineTo(359f, 820f)
                close()
                moveTo(480f, 547f)
                lineTo(675f, 820f)
                lineTo(480f, 547f)
                lineTo(285f, 820f)
                lineTo(480f, 547f)
                close()
            }
        }.build()
        return _Camping!!
    }

@Suppress("ObjectPropertyName")
private var _Camping: ImageVector? = null
