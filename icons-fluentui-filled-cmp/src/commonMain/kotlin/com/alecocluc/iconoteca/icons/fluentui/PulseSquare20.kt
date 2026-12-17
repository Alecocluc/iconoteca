package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PulseSquare20: ImageVector
    get() {
        if (_PulseSquare20 != null) {
            return _PulseSquare20!!
        }
        _PulseSquare20 = ImageVector.Builder(
            name = "PulseSquare20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                close()
                moveTo(8.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.32f)
                lineTo(6.65f, 10f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(7f)
                curveToRelative(0.2f, 0f, 0.4f, -0.13f, 0.47f, -0.32f)
                lineToRelative(1.02f, -2.73f)
                lineToRelative(2.04f, 5.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.92f, 0.05f)
                lineTo(12.8f, 11f)
                horizontalLineToRelative(1.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, 0.28f)
                lineToRelative(-0.97f, 1.95f)
                lineToRelative(-2.1f, -5.9f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8.5f, 6f)
                close()
            }
        }.build()
        return _PulseSquare20!!
    }

@Suppress("ObjectPropertyName")
private var _PulseSquare20: ImageVector? = null
