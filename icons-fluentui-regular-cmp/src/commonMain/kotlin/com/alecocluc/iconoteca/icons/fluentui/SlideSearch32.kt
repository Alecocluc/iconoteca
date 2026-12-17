package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideSearch32: ImageVector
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
                moveTo(6.5f, 4f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 8.5f)
                verticalLineToRelative(7.91f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 2f, -1.29f)
                verticalLineTo(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 6f)
                horizontalLineToRelative(19f)
                arcTo(2.5f, 2.5f, 0f, false, true, 28f, 8.5f)
                verticalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(14.54f)
                lineToRelative(1.73f, 1.73f)
                lineToRelative(0.23f, 0.27f)
                horizontalLineToRelative(9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 4f)
                horizontalLineToRelative(-19f)
                close()
                moveToRelative(3.2f, 11f)
                arcToRelative(7.51f, 7.51f, 0f, false, true, 2.89f, 2f)
                horizontalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9.7f)
                close()
                moveToRelative(9.3f, 7f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(0f, -0.7f, -0.1f, -1.36f, -0.27f, -2f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                close()
                moveTo(8f, 11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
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
