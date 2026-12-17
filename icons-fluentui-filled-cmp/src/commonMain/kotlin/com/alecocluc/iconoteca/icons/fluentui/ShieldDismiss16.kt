package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldDismiss16: ImageVector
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
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 3.22f, -1.64f, 5.4f, -4.84f, 6.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0f)
                curveTo(4.64f, 12.91f, 3f, 10.72f, 3f, 7.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                curveToRelative(1.53f, 0f, 2.9f, -0.61f, 4.15f, -1.85f)
                close()
                moveTo(6.53f, 5.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.63f, 0.06f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, 0.63f)
                lineTo(7.3f, 8f)
                lineTo(5.9f, 9.4f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, 0.63f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.2f, 0.14f, 0.46f, 0.12f, 0.63f, -0.06f)
                lineTo(8f, 8.7f)
                lineToRelative(1.4f, 1.4f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.2f, 0.14f, 0.46f, 0.12f, 0.63f, -0.06f)
                lineToRelative(0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.06f, -0.63f)
                lineTo(8.7f, 8f)
                lineToRelative(1.4f, -1.4f)
                lineToRelative(0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.06f, -0.63f)
                lineToRelative(-0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.63f, 0.06f)
                lineTo(8f, 7.3f)
                lineTo(6.6f, 5.9f)
                lineToRelative(-0.07f, -0.06f)
                close()
            }
        }.build()
        return _ShieldDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldDismiss16: ImageVector? = null
