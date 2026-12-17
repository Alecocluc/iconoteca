package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenDismiss20: ImageVector
    get() {
        if (_PenDismiss20 != null) {
            return _PenDismiss20!!
        }
        _PenDismiss20 = ImageVector.Builder(
            name = "PenDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.18f, 2.93f)
                arcToRelative(2.97f, 2.97f, 0f, false, false, -4.26f, -0.06f)
                lineToRelative(-9.37f, 9.38f)
                curveToRelative(-0.33f, 0.32f, -0.56f, 0.74f, -0.66f, 1.2f)
                lineToRelative(-0.88f, 3.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.92f, -0.88f)
                curveToRelative(0.47f, -0.1f, 0.9f, -0.33f, 1.24f, -0.67f)
                lineTo(8.2f, 16f)
                curveToRelative(-0.11f, -0.39f, -0.18f, -0.8f, -0.2f, -1.21f)
                lineToRelative(-0.95f, 0.94f)
                curveToRelative(-0.2f, 0.2f, -0.46f, 0.35f, -0.74f, 0.4f)
                lineToRelative(-3.16f, 0.71f)
                lineToRelative(0.7f, -3.18f)
                curveToRelative(0.07f, -0.27f, 0.2f, -0.51f, 0.4f, -0.7f)
                lineToRelative(9.37f, -9.38f)
                arcToRelative(1.97f, 1.97f, 0f, false, true, 2.79f, 2.8f)
                lineTo(13.78f, 9f)
                curveToRelative(0.42f, 0.02f, 0.83f, 0.09f, 1.22f, 0.2f)
                lineToRelative(2.13f, -2.13f)
                arcToRelative(2.97f, 2.97f, 0f, false, false, 0.05f, -4.15f)
                close()
                moveTo(18f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.15f, 1.14f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _PenDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _PenDismiss20: ImageVector? = null
