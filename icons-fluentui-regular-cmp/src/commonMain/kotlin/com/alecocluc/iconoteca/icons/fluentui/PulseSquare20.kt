package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PulseSquare20: ImageVector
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
                moveTo(6f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(2.5f, 2f)
                curveToRelative(0.21f, 0f, 0.4f, 0.13f, 0.47f, 0.33f)
                lineToRelative(2.1f, 5.9f)
                lineToRelative(0.98f, -1.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.45f, -0.28f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1.7f)
                lineToRelative(-1.35f, 2.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.92f, -0.05f)
                lineTo(8.49f, 7.95f)
                lineToRelative(-1.02f, 2.73f)
                arcTo(0.5f, 0.5f, 0f, false, true, 7f, 11f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.15f)
                lineToRelative(1.38f, -3.68f)
                arcTo(0.5f, 0.5f, 0f, false, true, 8.5f, 6f)
                close()
            }
        }.build()
        return _PulseSquare20!!
    }

@Suppress("ObjectPropertyName")
private var _PulseSquare20: ImageVector? = null
