package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideSearch32: ImageVector
    get() {
        if (_SlideSearch32 != null) {
            return _SlideSearch32!!
        }
        _SlideSearch32 = ImageVector.Builder(
            name = "SlideSearch32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 8.5f)
                verticalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-9f)
                curveToRelative(-0.07f, -0.1f, -0.15f, -0.18f, -0.23f, -0.27f)
                lineToRelative(-2.5f, -2.5f)
                curveToRelative(0.47f, -0.98f, 0.73f, -2.07f, 0.73f, -3.23f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4.77f)
                arcToRelative(7.49f, 7.49f, 0f, false, false, -1.64f, -3f)
                horizontalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9.7f)
                arcTo(7.48f, 7.48f, 0f, false, false, 2f, 16.41f)
                verticalLineTo(8.5f)
                close()
                moveTo(8f, 11f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveTo(7f, 28f)
                curveToRelative(1.3f, 0f, 2.5f, -0.41f, 3.48f, -1.1f)
                lineToRelative(3.31f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineToRelative(-3.32f, -3.32f)
                arcTo(6f, 6f, 0f, true, false, 7f, 28f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
            }
        }.build()
        return _SlideSearch32!!
    }

@Suppress("ObjectPropertyName")
private var _SlideSearch32: ImageVector? = null
