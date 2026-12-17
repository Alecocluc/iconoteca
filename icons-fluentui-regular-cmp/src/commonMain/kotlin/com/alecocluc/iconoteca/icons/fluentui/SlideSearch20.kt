package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideSearch20: ImageVector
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
                moveTo(5.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(3.03f, 3.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -0.68f, -1f)
                horizontalLineToRelative(6.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(8.53f)
                close()
                moveToRelative(0.47f, 2f)
                curveToRelative(0f, 0.17f, 0f, 0.34f, -0.03f, 0.5f)
                horizontalLineToRelative(3.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8.97f)
                curveToRelative(0.02f, 0.16f, 0.03f, 0.33f, 0.03f, 0.5f)
                close()
                moveToRelative(-6f, -6f)
                verticalLineToRelative(1.76f)
                curveToRelative(-0.36f, 0.12f, -0.7f, 0.3f, -1f, 0.5f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 6.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5.38f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(6.38f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-11f)
                curveTo(3.67f, 5f, 3f, 5.67f, 3f, 6.5f)
                close()
                moveTo(4.5f, 16f)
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
