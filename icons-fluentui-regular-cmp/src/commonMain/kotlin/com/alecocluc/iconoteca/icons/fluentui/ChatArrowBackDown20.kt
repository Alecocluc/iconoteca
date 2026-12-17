package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatArrowBackDown20: ImageVector
    get() {
        if (_ChatArrowBackDown20 != null) {
            return _ChatArrowBackDown20!!
        }
        _ChatArrowBackDown20 = ImageVector.Builder(
            name = "ChatArrowBackDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8.25f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.01f, -0.66f)
                arcToRelative(7f, 7f, 0f, true, false, -13.1f, 3.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.07f, 0.28f)
                lineToRelative(-0.02f, 0.1f)
                lineToRelative(-0.75f, 3.01f)
                lineToRelative(3.02f, -0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.19f, -0.01f)
                lineToRelative(0.09f, 0.02f)
                lineToRelative(0.09f, 0.04f)
                curveToRelative(0.92f, 0.51f, 1.94f, 0.82f, 3.01f, 0.88f)
                curveToRelative(0.19f, 0.36f, 0.4f, 0.7f, 0.66f, 1f)
                arcToRelative(7.93f, 7.93f, 0f, false, true, -3.86f, -0.85f)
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
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                close()
                moveToRelative(4.5f, 8f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(-0.9f, 6.4f)
                lineToRelative(-0.9f, -0.9f)
                horizontalLineToRelative(1.55f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17f, 12.75f)
                verticalLineToRelative(-0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(0.9f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, -0.7f)
                lineToRelative(-1.76f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.76f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                close()
            }
        }.build()
        return _ChatArrowBackDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatArrowBackDown20: ImageVector? = null
