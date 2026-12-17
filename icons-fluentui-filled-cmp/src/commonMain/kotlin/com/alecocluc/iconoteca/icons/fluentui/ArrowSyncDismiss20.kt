package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSyncDismiss20: ImageVector
    get() {
        if (_ArrowSyncDismiss20 != null) {
            return _ArrowSyncDismiss20!!
        }
        _ArrowSyncDismiss20 = ImageVector.Builder(
            name = "ArrowSyncDismiss20",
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
                arcToRelative(6.5f, 6.5f, 0f, false, true, 5.28f, -11.55f)
                lineToRelative(0.02f, -0.02f)
                close()
                moveTo(8.6f, 16.36f)
                lineToRelative(0.02f, -0.02f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, 5.99f, -1.74f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -0.7f, -9.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.6f, -0.8f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -4.07f, 13.5f)
                lineToRelative(0.98f, 0.98f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.71f)
                lineToRelative(-2.12f, -2.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(15f, 10f)
                arcToRelative(5f, 5f, 0f, true, true, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
                moveToRelative(-3.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(10f, 9.29f)
                lineTo(8.85f, 8.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(9.29f, 10f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(10f, 10.71f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(10.71f, 10f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _ArrowSyncDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncDismiss20: ImageVector? = null
