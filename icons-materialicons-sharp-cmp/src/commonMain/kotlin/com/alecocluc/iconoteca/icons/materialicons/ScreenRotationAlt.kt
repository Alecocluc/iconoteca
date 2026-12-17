package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ScreenRotationAlt: ImageVector
    get() {
        if (_ScreenRotationAlt != null) {
            return _ScreenRotationAlt!!
        }
        _ScreenRotationAlt = ImageVector.Builder(
            name = "ScreenRotationAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4f, 7.59f)
                lineToRelative(6.41f, -6.41f)
                lineTo(20.24f, 11f)
                horizontalLineToRelative(-2.83f)
                lineTo(10.4f, 4f)
                lineTo(5.41f, 9f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2.59f)
                close()
                moveTo(20f, 19f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.59f)
                lineToRelative(-4.99f, 5f)
                lineToRelative(-7.01f, -7f)
                horizontalLineTo(3.76f)
                lineToRelative(9.83f, 9.83f)
                lineTo(20f, 16.41f)
                verticalLineTo(19f)
                close()
            }
        }.build()
        return _ScreenRotationAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenRotationAlt: ImageVector? = null
