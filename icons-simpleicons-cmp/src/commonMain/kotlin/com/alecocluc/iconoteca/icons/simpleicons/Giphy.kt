package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Giphy: ImageVector
    get() {
        if (_Giphy != null) {
            return _Giphy!!
        }
        _Giphy = ImageVector.Builder(
            name = "Giphy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.666f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(18.668f)
                verticalLineTo(8.666f)
                lineToRelative(-2.668f, 2.668f)
                verticalLineToRelative(10f)
                horizontalLineTo(5.334f)
                verticalLineTo(2.668f)
                horizontalLineTo(10f)
                lineTo(12.666f, 0f)
                close()
                moveToRelative(10.668f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(8f)
                verticalLineTo(5.334f)
                horizontalLineToRelative(-2.668f)
                verticalLineTo(2.668f)
                horizontalLineTo(16f)
                verticalLineTo(0f)
            }
        }.build()
        return _Giphy!!
    }

@Suppress("ObjectPropertyName")
private var _Giphy: ImageVector? = null
