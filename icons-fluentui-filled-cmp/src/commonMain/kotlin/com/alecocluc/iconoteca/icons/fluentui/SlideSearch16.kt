package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideSearch16: ImageVector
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
                moveTo(1f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 2f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 4.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(9.12f)
                lineToRelative(-0.56f, -0.56f)
                arcTo(4.48f, 4.48f, 0f, false, false, 8.97f, 10f)
                horizontalLineToRelative(1.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8.74f)
                curveToRelative(-0.12f, -0.36f, -0.3f, -0.7f, -0.5f, -1f)
                horizontalLineToRelative(3.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7.33f)
                curveToRelative(-0.77f, -0.63f, -1.76f, -1f, -2.83f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                arcTo(4.5f, 4.5f, 0f, false, false, 1f, 7.67f)
                verticalLineTo(4.5f)
                close()
                moveTo(4.5f, 14f)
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
