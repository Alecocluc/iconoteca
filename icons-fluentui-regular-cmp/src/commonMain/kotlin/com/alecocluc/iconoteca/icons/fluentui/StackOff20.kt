package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StackOff20: ImageVector
    get() {
        if (_StackOff20 != null) {
            return _StackOff20!!
        }
        _StackOff20 = ImageVector.Builder(
            name = "StackOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(0.59f, 0.6f)
                arcTo(2f, 2f, 0f, false, false, 2f, 5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(0.1f, 0f, 0.18f, 0f, 0.27f, -0.02f)
                lineToRelative(0.82f, 0.82f)
                arcTo(3f, 3f, 0f, false, true, 12f, 14f)
                horizontalLineTo(4.27f)
                curveToRelative(0.34f, 0.6f, 0.99f, 1f, 1.73f, 1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.66f, 0f, 1.3f, -0.16f, 1.84f, -0.45f)
                lineToRelative(0.74f, 0.74f)
                curveToRelative(-0.75f, 0.45f, -1.64f, 0.71f, -2.58f, 0.71f)
                horizontalLineTo(6.27f)
                curveToRelative(0.34f, 0.6f, 0.99f, 1f, 1.73f, 1f)
                horizontalLineToRelative(4f)
                curveToRelative(1.22f, 0f, 2.36f, -0.36f, 3.3f, -0.99f)
                lineToRelative(1.85f, 1.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(11.3f, 12f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.45f, -0.84f)
                lineTo(11.3f, 12f)
                close()
                moveTo(13f, 5f)
                verticalLineToRelative(5.88f)
                lineToRelative(0.86f, 0.86f)
                arcTo(2f, 2f, 0f, false, false, 14f, 11f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5.12f)
                lineToRelative(1f, 1f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveToRelative(1.6f, 7.49f)
                lineToRelative(0.73f, 0.72f)
                curveToRelative(0.42f, -0.63f, 0.67f, -1.4f, 0.67f, -2.21f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                verticalLineTo(11f)
                curveToRelative(0f, 0.54f, -0.14f, 1.05f, -0.4f, 1.49f)
                close()
                moveToRelative(1.45f, 1.44f)
                lineToRelative(0.72f, 0.72f)
                arcTo(5.97f, 5.97f, 0f, false, false, 18f, 11f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                verticalLineTo(11f)
                curveToRelative(0f, 1.1f, -0.35f, 2.1f, -0.95f, 2.93f)
                close()
            }
        }.build()
        return _StackOff20!!
    }

@Suppress("ObjectPropertyName")
private var _StackOff20: ImageVector? = null
