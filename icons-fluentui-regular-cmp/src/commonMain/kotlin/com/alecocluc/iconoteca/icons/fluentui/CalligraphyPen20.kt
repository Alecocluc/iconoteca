package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalligraphyPen20: ImageVector
    get() {
        if (_CalligraphyPen20 != null) {
            return _CalligraphyPen20!!
        }
        _CalligraphyPen20 = ImageVector.Builder(
            name = "CalligraphyPen20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                curveTo(5f, 5.33f, 5.67f, 6f, 6.5f, 6f)
                horizontalLineToRelative(0.21f)
                lineTo(5.25f, 9.08f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.1f, 2.33f)
                lineToRelative(3.47f, 5.91f)
                arcToRelative(1.37f, 1.37f, 0f, false, false, 2.36f, 0f)
                lineToRelative(3.47f, -5.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.1f, -2.34f)
                lineTo(13.29f, 6f)
                horizontalLineToRelative(0.21f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                close()
                moveTo(12.18f, 6f)
                lineToRelative(1.67f, 3.5f)
                curveToRelative(0.2f, 0.46f, 0.18f, 0.98f, -0.07f, 1.4f)
                lineToRelative(-3.28f, 5.61f)
                verticalLineToRelative(-5.64f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(5.64f)
                lineToRelative(-3.28f, -5.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.07f, -1.4f)
                lineTo(7.82f, 6f)
                horizontalLineToRelative(4.36f)
                close()
            }
        }.build()
        return _CalligraphyPen20!!
    }

@Suppress("ObjectPropertyName")
private var _CalligraphyPen20: ImageVector? = null
