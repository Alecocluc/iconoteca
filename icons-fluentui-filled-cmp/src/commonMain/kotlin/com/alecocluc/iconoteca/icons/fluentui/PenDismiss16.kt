package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PenDismiss16: ImageVector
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
                moveTo(9.73f, 1.56f)
                arcToRelative(1.91f, 1.91f, 0f, false, true, 2.71f, 2.7f)
                lineToRelative(-0.84f, 0.85f)
                arcTo(5.53f, 5.53f, 0f, false, false, 5f, 10.5f)
                curveToRelative(0f, 0.38f, 0.04f, 0.74f, 0.11f, 1.1f)
                lineToRelative(-0.06f, 0.06f)
                curveToRelative(-0.19f, 0.18f, -0.4f, 0.32f, -0.65f, 0.4f)
                lineToRelative(-2.74f, 0.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.91f, -2.74f)
                curveToRelative(0.08f, -0.24f, 0.22f, -0.46f, 0.4f, -0.65f)
                lineToRelative(7.4f, -7.39f)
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
