package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ScreenRotationAlt: ImageVector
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
                lineToRelative(5f, -5f)
                curveToRelative(0.78f, -0.78f, 2.05f, -0.78f, 2.83f, 0f)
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
                lineToRelative(8.41f, 8.41f)
                curveToRelative(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0f)
                lineToRelative(5f, -5f)
                verticalLineTo(19f)
                close()
            }
        }.build()
        return _ScreenRotationAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenRotationAlt: ImageVector? = null
