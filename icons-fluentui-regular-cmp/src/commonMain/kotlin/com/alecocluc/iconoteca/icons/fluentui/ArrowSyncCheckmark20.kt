package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSyncCheckmark20: ImageVector
    get() {
        if (_ArrowSyncCheckmark20 != null) {
            return _ArrowSyncCheckmark20!!
        }
        _ArrowSyncCheckmark20 = ImageVector.Builder(
            name = "ArrowSyncCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.41f, 3.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.71f)
                lineTo(9.3f, 0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -4.08f, 13.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, -0.8f)
                arcTo(6.5f, 6.5f, 0f, false, true, 11.4f, 3.66f)
                lineToRelative(0.01f, -0.02f)
                close()
                moveTo(8.6f, 16.36f)
                lineToRelative(0.01f, -0.01f)
                curveToRelative(0.41f, 0.09f, 0.83f, 0.14f, 1.27f, 0.15f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, 4.74f, -1.9f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -0.7f, -9.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.6f, -0.8f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -4.07f, 13.5f)
                lineToRelative(0.98f, 0.98f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.71f)
                lineToRelative(-2.12f, -2.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(3.76f, -8.21f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(9f, 10.79f)
                lineToRelative(2.65f, -2.64f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(5f, 10f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
                close()
                moveToRelative(5f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _ArrowSyncCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncCheckmark20: ImageVector? = null
