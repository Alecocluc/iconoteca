package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideSearch20: ImageVector
    get() {
        if (_SlideSearch20 != null) {
            return _SlideSearch20!!
        }
        _SlideSearch20 = ImageVector.Builder(
            name = "SlideSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 6.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5.38f)
                lineToRelative(-1.56f, -1.56f)
                curveToRelative(0.21f, -0.44f, 0.36f, -0.93f, 0.41f, -1.44f)
                horizontalLineToRelative(3.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8.97f)
                arcToRelative(4.47f, 4.47f, 0f, false, false, -0.44f, -1.5f)
                horizontalLineToRelative(5.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7.85f)
                arcTo(4.49f, 4.49f, 0f, false, false, 2f, 8.76f)
                verticalLineTo(6.5f)
                close()
                moveToRelative(3.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-1f, 9f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(7.3f, 14.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 4.5f, 16f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _SlideSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _SlideSearch20: ImageVector? = null
