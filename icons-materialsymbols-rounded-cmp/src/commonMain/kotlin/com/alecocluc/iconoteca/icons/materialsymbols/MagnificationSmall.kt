package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MagnificationSmall: ImageVector
    get() {
        if (_MagnificationSmall != null) {
            return _MagnificationSmall!!
        }
        _MagnificationSmall = ImageVector.Builder(
            name = "MagnificationSmall",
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
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(331f, 409f)
                quadTo(354f, 386f, 354f, 353f)
                quadTo(354f, 320f, 331f, 297f)
                quadTo(308f, 274f, 275f, 274f)
                quadTo(242f, 274f, 219f, 297f)
                quadTo(196f, 320f, 196f, 353f)
                quadTo(196f, 386f, 219f, 409f)
                quadTo(242f, 432f, 275f, 432f)
                quadTo(308f, 432f, 331f, 409f)
                close()
            }
        }.build()
        return _MagnificationSmall!!
    }

@Suppress("ObjectPropertyName")
private var _MagnificationSmall: ImageVector? = null
