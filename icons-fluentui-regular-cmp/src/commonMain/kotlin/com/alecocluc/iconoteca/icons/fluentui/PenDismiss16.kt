package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenDismiss16: ImageVector
    get() {
        if (_PenDismiss16 != null) {
            return _PenDismiss16!!
        }
        _PenDismiss16 = ImageVector.Builder(
            name = "PenDismiss16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.44f, 1.56f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, -2.7f, 0f)
                lineToRelative(-7.4f, 7.4f)
                curveToRelative(-0.18f, 0.18f, -0.32f, 0.4f, -0.4f, 0.64f)
                lineToRelative(-0.91f, 2.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.63f)
                lineToRelative(2.74f, -0.91f)
                curveToRelative(0.24f, -0.08f, 0.46f, -0.22f, 0.65f, -0.4f)
                lineToRelative(0.06f, -0.06f)
                arcToRelative(5.53f, 5.53f, 0f, false, true, -0.1f, -1.31f)
                lineToRelative(-0.67f, 0.66f)
                arcToRelative(0.65f, 0.65f, 0f, false, true, -0.26f, 0.16f)
                lineToRelative(-1.79f, 0.6f)
                lineToRelative(0.6f, -1.8f)
                curveToRelative(0.03f, -0.09f, 0.08f, -0.18f, 0.16f, -0.25f)
                lineToRelative(7.39f, -7.4f)
                arcToRelative(0.91f, 0.91f, 0f, true, true, 1.3f, 1.3f)
                lineTo(10.28f, 5f)
                arcToRelative(5.6f, 5.6f, 0f, false, true, 1.3f, 0.11f)
                lineToRelative(0.85f, -0.84f)
                curveToRelative(0.75f, -0.75f, 0.75f, -1.96f, 0f, -2.71f)
                close()
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(10.5f, 9.79f)
                lineTo(9.35f, 8.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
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
        return _PenDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _PenDismiss16: ImageVector? = null
