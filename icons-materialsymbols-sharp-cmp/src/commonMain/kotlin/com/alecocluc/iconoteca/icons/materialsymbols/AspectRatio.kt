package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.AspectRatio: ImageVector
    get() {
        if (_AspectRatio != null) {
            return _AspectRatio!!
        }
        _AspectRatio = ImageVector.Builder(
            name = "AspectRatio",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(577f, 686f)
                lineTo(768f, 686f)
                lineTo(768f, 492f)
                lineTo(708f, 492f)
                lineTo(708f, 626f)
                lineTo(577f, 626f)
                lineTo(577f, 686f)
                close()
                moveTo(193f, 468f)
                lineTo(253f, 468f)
                lineTo(253f, 334f)
                lineTo(384f, 334f)
                lineTo(384f, 274f)
                lineTo(193f, 274f)
                lineTo(193f, 468f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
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
            }
        }.build()
        return _AspectRatio!!
    }

@Suppress("ObjectPropertyName")
private var _AspectRatio: ImageVector? = null
