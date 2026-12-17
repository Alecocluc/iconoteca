package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatHistory20: ImageVector
    get() {
        if (_ChatHistory20 != null) {
            return _ChatHistory20!!
        }
        _ChatHistory20 = ImageVector.Builder(
            name = "ChatHistory20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, -3.61f, 15.14f)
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
                curveToRelative(0f, -0.55f, 0.06f, -1.08f, 0.16f, -1.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.61f, -0.4f)
                curveToRelative(0.31f, 0.09f, 0.42f, 0.4f, 0.36f, 0.68f)
                lineToRelative(-0.01f, 0.04f)
                arcToRelative(7.04f, 7.04f, 0f, false, false, 0.77f, 4.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.07f, 0.28f)
                lineToRelative(-0.02f, 0.1f)
                lineToRelative(-0.75f, 3.01f)
                lineToRelative(3.02f, -0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.19f, -0.01f)
                lineToRelative(0.09f, 0.02f)
                lineToRelative(0.09f, 0.04f)
                arcTo(7f, 7f, 0f, true, false, 4.26f, 6f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.99f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(1.2f)
                arcTo(7.98f, 7.98f, 0f, false, true, 10f, 2f)
                close()
                moveTo(4.34f, 8f)
                arcTo(5.99f, 5.99f, 0f, false, false, 4f, 9.98f)
                verticalLineToRelative(0.28f)
                lineToRelative(0.03f, 0.31f)
                curveToRelative(0.07f, 0.75f, 0.27f, 1.47f, 0.6f, 2.13f)
                lineToRelative(0.42f, 0.78f)
                lineToRelative(-0.49f, 1.96f)
                lineToRelative(1.97f, -0.5f)
                lineToRelative(0.78f, 0.42f)
                arcToRelative(6f, 6f, 0f, true, false, -0.64f, -10.35f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6.5f, 8f)
                horizontalLineTo(4.34f)
                close()
                moveTo(10f, 7.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
            }
        }.build()
        return _ChatHistory20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatHistory20: ImageVector? = null
