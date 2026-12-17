package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hsbc: ImageVector
    get() {
        if (_Hsbc != null) {
            return _Hsbc!!
        }
        _Hsbc = ImageVector.Builder(
            name = "Hsbc",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(24f, 12.007f)
                lineToRelative(-5.996f, 5.997f)
                verticalLineTo(5.996f)
                lineTo(24f, 12.007f)
                close()
                moveToRelative(-5.996f, -6.01f)
                horizontalLineTo(6.01f)
                lineToRelative(5.996f, 6.01f)
                lineToRelative(5.997f, -6.01f)
                close()
                moveTo(0f, 12.006f)
                lineToRelative(6.01f, 5.997f)
                verticalLineTo(5.996f)
                lineTo(0f, 12.007f)
                close()
                moveToRelative(6.01f, 5.997f)
                horizontalLineToRelative(11.994f)
                lineToRelative(-5.997f, -5.997f)
                lineToRelative(-5.996f, 5.997f)
                close()
            }
        }.build()
        return _Hsbc!!
    }

@Suppress("ObjectPropertyName")
private var _Hsbc: ImageVector? = null
