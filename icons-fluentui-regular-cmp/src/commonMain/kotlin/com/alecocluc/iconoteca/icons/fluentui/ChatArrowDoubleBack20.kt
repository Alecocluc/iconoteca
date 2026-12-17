package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatArrowDoubleBack20: ImageVector
    get() {
        if (_ChatArrowDoubleBack20 != null) {
            return _ChatArrowDoubleBack20!!
        }
        _ChatArrowDoubleBack20 = ImageVector.Builder(
            name = "ChatArrowDoubleBack20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.99f,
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
                moveToRelative(9f, 12.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-5.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                lineToRelative(1.14f, -1.15f)
                close()
                moveToRelative(1.86f, 0.65f)
                lineToRelative(0.64f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.64f, -0.65f)
                horizontalLineTo(17f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-1.8f)
                close()
            }
        }.build()
        return _ChatArrowDoubleBack20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatArrowDoubleBack20: ImageVector? = null
