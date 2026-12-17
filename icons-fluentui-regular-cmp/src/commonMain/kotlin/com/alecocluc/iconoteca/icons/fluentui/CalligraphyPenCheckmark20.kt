package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalligraphyPenCheckmark20: ImageVector
    get() {
        if (_CalligraphyPenCheckmark20 != null) {
            return _CalligraphyPenCheckmark20!!
        }
        _CalligraphyPenCheckmark20 = ImageVector.Builder(
            name = "CalligraphyPenCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(2.35f, -5.65f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(0.65f, 0.64f)
                lineToRelative(2.65f, -2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.85f, 10.99f)
                arcToRelative(5.64f, 5.64f, 0f, false, true, -1.09f, -0.04f)
                lineToRelative(-3.26f, 5.56f)
                verticalLineToRelative(-5.64f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(5.64f)
                lineToRelative(-3.28f, -5.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.07f, -1.4f)
                lineTo(7.82f, 6f)
                horizontalLineToRelative(1.2f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 0f, -1f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                curveTo(5f, 5.33f, 5.67f, 6f, 6.5f, 6f)
                horizontalLineToRelative(0.21f)
                lineTo(5.25f, 9.08f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.1f, 2.33f)
                lineToRelative(3.47f, 5.91f)
                arcToRelative(1.37f, 1.37f, 0f, false, false, 2.36f, 0f)
                lineToRelative(3.47f, -5.9f)
                curveToRelative(0.08f, -0.14f, 0.14f, -0.28f, 0.2f, -0.43f)
                close()
            }
        }.build()
        return _CalligraphyPenCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _CalligraphyPenCheckmark20: ImageVector? = null
