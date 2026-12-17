package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalligraphyPen20: ImageVector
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
                horizontalLineToRelative(0.2f)
                lineTo(5.24f, 9.08f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.1f, 2.33f)
                lineToRelative(3.47f, 5.91f)
                curveToRelative(0.16f, 0.27f, 0.4f, 0.48f, 0.69f, 0.59f)
                verticalLineToRelative(-7.04f)
                arcToRelative(1f, 1f, 0f, true, true, 1f, 0f)
                verticalLineToRelative(7.03f)
                curveToRelative(0.28f, -0.11f, 0.52f, -0.31f, 0.67f, -0.58f)
                lineToRelative(3.47f, -5.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.1f, -2.34f)
                lineTo(13.28f, 6f)
                horizontalLineToRelative(0.22f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _CalligraphyPen20!!
    }

@Suppress("ObjectPropertyName")
private var _CalligraphyPen20: ImageVector? = null
