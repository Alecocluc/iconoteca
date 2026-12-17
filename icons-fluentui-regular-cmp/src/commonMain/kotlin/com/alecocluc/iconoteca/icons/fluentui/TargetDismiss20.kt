package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TargetDismiss20: ImageVector
    get() {
        if (_TargetDismiss20 != null) {
            return _TargetDismiss20!!
        }
        _TargetDismiss20 = ImageVector.Builder(
            name = "TargetDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 10f)
                arcToRelative(7f, 7f, 0f, false, false, 6.6f, 6.99f)
                curveToRelative(0.18f, 0.36f, 0.4f, 0.7f, 0.65f, 1f)
                lineTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -7.75f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.01f, -0.66f)
                arcTo(7f, 7f, 0f, false, false, 3f, 10f)
                close()
                moveToRelative(6.03f, 3.88f)
                arcToRelative(4f, 4f, 0f, true, true, 4.85f, -4.85f)
                arcToRelative(5.56f, 5.56f, 0f, false, true, 1.02f, -0.02f)
                arcToRelative(5f, 5f, 0f, true, false, -5.89f, 5.9f)
                arcToRelative(5.58f, 5.58f, 0f, false, true, 0.02f, -1.03f)
                close()
                moveToRelative(0.86f, -2.38f)
                curveToRelative(0.42f, -0.64f, 0.97f, -1.19f, 1.6f, -1.6f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -1.6f, 1.6f)
                close()
                moveTo(14.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(1.85f, -6.35f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.14f, 1.15f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.15f, -1.14f)
                lineToRelative(-1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1.14f, -1.15f)
                lineToRelative(-1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(1.15f, 1.14f)
                lineToRelative(1.15f, -1.14f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _TargetDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _TargetDismiss20: ImageVector? = null
