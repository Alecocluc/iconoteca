package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PenDismiss20: ImageVector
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
                moveTo(12.92f, 2.87f)
                arcToRelative(2.97f, 2.97f, 0f, false, true, 4.2f, 4.21f)
                lineTo(15f, 9.21f)
                arcTo(5.5f, 5.5f, 0f, false, false, 8.2f, 16f)
                lineToRelative(-0.43f, 0.44f)
                curveToRelative(-0.34f, 0.34f, -0.77f, 0.57f, -1.24f, 0.68f)
                lineToRelative(-3.92f, 0.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.6f)
                lineToRelative(0.88f, -3.95f)
                curveToRelative(0.1f, -0.45f, 0.33f, -0.86f, 0.66f, -1.2f)
                lineToRelative(9.37f, -9.37f)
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
