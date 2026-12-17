package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideSearch16: ImageVector
    get() {
        if (_SlideSearch16 != null) {
            return _SlideSearch16!!
        }
        _SlideSearch16 = ImageVector.Builder(
            name = "SlideSearch16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 4.5f)
                verticalLineToRelative(3.17f)
                curveToRelative(0.29f, -0.35f, 0.62f, -0.66f, 1f, -0.91f)
                verticalLineTo(4.5f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(8.74f)
                curveToRelative(-0.05f, 0.15f, -0.11f, 0.3f, -0.18f, 0.44f)
                lineToRelative(0.56f, 0.56f)
                horizontalLineToRelative(3.38f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 2f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(3.83f, 5f)
                curveToRelative(0.35f, 0.29f, 0.66f, 0.62f, 0.91f, 1f)
                horizontalLineToRelative(3.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7.33f)
                close()
                moveToRelative(1.41f, 2f)
                curveToRelative(0.12f, 0.32f, 0.2f, 0.65f, 0.23f, 1f)
                horizontalLineToRelative(1.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8.74f)
                close()
                moveTo(7.5f, 6f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveToRelative(-3f, 8f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(7.3f, 12.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 4.5f, 14f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _SlideSearch16!!
    }

@Suppress("ObjectPropertyName")
private var _SlideSearch16: ImageVector? = null
