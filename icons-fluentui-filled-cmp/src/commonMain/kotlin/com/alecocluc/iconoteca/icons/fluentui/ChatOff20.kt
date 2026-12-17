package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatOff20: ImageVector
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
                lineTo(16f, 15.3f)
                lineToRelative(1.85f, 1.85f)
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
                moveToRelative(6.97f, 6.98f)
                lineToRelative(-0.68f, -0.68f)
                horizontalLineTo(7.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(10.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.38f, -0.32f)
                close()
                moveTo(8.29f, 9f)
                lineToRelative(-0.97f, -0.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 0.96f)
                lineTo(7.5f, 9f)
                horizontalLineToRelative(0.8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 9f)
                horizontalLineToRelative(-1.38f)
                lineToRelative(5.5f, 5.5f)
                arcTo(8f, 8f, 0f, false, false, 5.5f, 3.39f)
                lineTo(10.11f, 8f)
                horizontalLineTo(12.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.09f)
                close()
            }
        }.build()
        return _ChatOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatOff20: ImageVector? = null
