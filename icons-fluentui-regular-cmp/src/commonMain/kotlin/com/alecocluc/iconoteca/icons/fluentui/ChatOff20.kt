package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatOff20: ImageVector
    get() {
        if (_ChatOff20 != null) {
            return _ChatOff20!!
        }
        _ChatOff20 = ImageVector.Builder(
            name = "ChatOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4.7f)
                lineTo(2.15f, 2.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(4.71f, 4f)
                lineToRelative(0.7f, 0.7f)
                lineToRelative(9.88f, 9.88f)
                lineToRelative(0.7f, 0.71f)
                lineToRelative(1.86f, 1.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(15.29f, 16f)
                arcToRelative(7.97f, 7.97f, 0f, false, true, -8.9f, 1.14f)
                lineToRelative(-0.12f, -0.07f)
                lineToRelative(-3.65f, 0.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.45f)
                verticalLineToRelative(-0.08f)
                lineToRelative(0.01f, -0.08f)
                lineToRelative(0.92f, -3.64f)
                lineToRelative(-0.07f, -0.12f)
                arcToRelative(7.95f, 7.95f, 0f, false, true, -0.83f, -2.9f)
                lineToRelative(-0.02f, -0.37f)
                lineTo(2f, 10f)
                curveToRelative(0f, -2.03f, 0.76f, -3.88f, 2f, -5.3f)
                close()
                moveToRelative(10.58f, 10.6f)
                lineToRelative(-3.61f, -3.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.38f, 0.31f)
                lineToRelative(-0.09f, 0.01f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineTo(10.3f)
                lineToRelative(-2f, -2f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.18f, -0.97f)
                lineTo(4.71f, 5.42f)
                arcToRelative(6.97f, 6.97f, 0f, false, false, -0.82f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.07f, 0.28f)
                lineToRelative(-0.02f, 0.1f)
                lineToRelative(-0.75f, 3.01f)
                lineToRelative(3.02f, -0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.19f, -0.01f)
                lineToRelative(0.09f, 0.02f)
                lineToRelative(0.09f, 0.04f)
                arcToRelative(6.97f, 6.97f, 0f, false, false, 8f, -0.82f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.62f, 14.5f)
                lineToRelative(-0.72f, -0.73f)
                arcTo(7f, 7f, 0f, false, false, 6.23f, 4.1f)
                lineToRelative(-0.73f, -0.72f)
                arcTo(8f, 8f, 0f, false, true, 16.61f, 14.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 9f)
                horizontalLineToRelative(-1.38f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(2.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineToRelative(-0.09f)
                close()
            }
        }.build()
        return _ChatOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatOff20: ImageVector? = null
