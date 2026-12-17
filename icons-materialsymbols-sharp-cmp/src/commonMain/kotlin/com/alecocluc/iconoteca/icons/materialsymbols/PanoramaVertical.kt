package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PanoramaVertical: ImageVector
    get() {
        if (_PanoramaVertical != null) {
            return _PanoramaVertical!!
        }
        _PanoramaVertical = ImageVector.Builder(
            name = "PanoramaVertical",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 820f)
                lineTo(733f, 820f)
                quadTo(704f, 738f, 692f, 652.5f)
                quadTo(680f, 567f, 680f, 480f)
                quadTo(680f, 393f, 692f, 307.5f)
                quadTo(704f, 222f, 733f, 140f)
                lineTo(228f, 140f)
                quadTo(256f, 222f, 268f, 307.5f)
                quadTo(280f, 393f, 280f, 480f)
                quadTo(280f, 567f, 268f, 652.5f)
                quadTo(256f, 738f, 228f, 820f)
                close()
                moveTo(140f, 880f)
                quadTo(163f, 833f, 191.5f, 725f)
                quadTo(220f, 617f, 220f, 480f)
                quadTo(220f, 343f, 191.5f, 235f)
                quadTo(163f, 127f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(797f, 127f, 768.5f, 235f)
                quadTo(740f, 343f, 740f, 480f)
                quadTo(740f, 617f, 768.5f, 725f)
                quadTo(797f, 833f, 820f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(481f, 480f)
                close()
            }
        }.build()
        return _PanoramaVertical!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaVertical: ImageVector? = null
