package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldDismiss16: ImageVector
    get() {
        if (_ShieldDismiss16 != null) {
            return _ShieldDismiss16!!
        }
        _ShieldDismiss16 = ImageVector.Builder(
            name = "ShieldDismiss16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.65f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                arcTo(5.71f, 5.71f, 0f, false, false, 12.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineTo(7.5f)
                curveToRelative(0f, 3.22f, -1.64f, 5.4f, -4.84f, 6.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0f)
                curveTo(4.74f, 12.94f, 3.1f, 10.85f, 3f, 7.8f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                curveToRelative(1.53f, 0f, 2.9f, -0.61f, 4.15f, -1.85f)
                close()
                moveTo(8f, 3.19f)
                arcToRelative(6.7f, 6.7f, 0f, false, true, -3.71f, 1.76f)
                lineTo(4f, 4.98f)
                verticalLineTo(7.5f)
                curveToRelative(0f, 2.64f, 1.22f, 4.4f, 3.74f, 5.37f)
                lineToRelative(0.26f, 0.1f)
                lineToRelative(0.26f, -0.1f)
                curveToRelative(2.43f, -0.93f, 3.65f, -2.61f, 3.74f, -5.1f)
                verticalLineTo(4.98f)
                arcToRelative(6.64f, 6.64f, 0f, false, true, -4f, -1.8f)
                close()
                moveTo(6.09f, 6.22f)
                lineToRelative(0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.64f, -0.06f)
                lineToRelative(0.07f, 0.06f)
                lineTo(8f, 7.29f)
                lineToRelative(1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.64f, -0.06f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.17f, 0.17f, 0.19f, 0.44f, 0.05f, 0.63f)
                lineToRelative(-0.06f, 0.07f)
                lineTo(8.71f, 8f)
                lineToRelative(1.14f, 1.15f)
                curveToRelative(0.18f, 0.17f, 0.2f, 0.44f, 0.06f, 0.63f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, 0.06f)
                lineToRelative(-0.07f, -0.06f)
                lineTo(8f, 8.71f)
                lineTo(6.85f, 9.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, 0.06f)
                lineToRelative(-0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, -0.63f)
                lineToRelative(0.06f, -0.07f)
                lineTo(7.29f, 8f)
                lineTo(6.15f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, -0.63f)
                lineToRelative(0.06f, -0.07f)
                lineToRelative(-0.06f, 0.07f)
                close()
            }
        }.build()
        return _ShieldDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldDismiss16: ImageVector? = null
