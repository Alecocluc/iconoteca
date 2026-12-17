package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SkipForwardTab20: ImageVector
    get() {
        if (_SkipForwardTab20 != null) {
            return _SkipForwardTab20!!
        }
        _SkipForwardTab20 = ImageVector.Builder(
            name = "SkipForwardTab20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.9f, 7.81f)
                curveTo(4.01f, 6.4f, 5.92f, 4.66f, 8.3f, 4.15f)
                curveToRelative(2.1f, -0.46f, 4.7f, 0.03f, 7.54f, 2.85f)
                horizontalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(2.75f)
                curveToRelative(-3.03f, -2.97f, -5.92f, -3.62f, -8.42f, -3.08f)
                curveTo(5.4f, 3.76f, 3.31f, 5.7f, 2.11f, 7.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.78f, 0.62f)
                close()
                moveTo(6.5f, 11f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(6f, 12.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _SkipForwardTab20!!
    }

@Suppress("ObjectPropertyName")
private var _SkipForwardTab20: ImageVector? = null
