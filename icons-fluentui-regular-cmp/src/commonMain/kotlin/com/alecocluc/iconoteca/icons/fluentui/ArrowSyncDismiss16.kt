package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSyncDismiss16: ImageVector
    get() {
        if (_ArrowSyncDismiss16 != null) {
            return _ArrowSyncDismiss16!!
        }
        _ArrowSyncDismiss16 = ImageVector.Builder(
            name = "ArrowSyncDismiss16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.08f, 3.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.07f)
                arcTo(5.99f, 5.99f, 0f, false, true, 8.2f, 14f)
                lineToRelative(0.65f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(0.26f, -0.27f)
                arcTo(5.08f, 5.08f, 0f, false, false, 13f, 8f)
                curveToRelative(0f, -1.57f, -0.72f, -2.97f, -1.85f, -3.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.07f, -0.7f)
                close()
                moveTo(7.15f, 0.65f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-0.26f, 0.27f)
                arcTo(5.06f, 5.06f, 0f, false, false, 3f, 8f)
                curveToRelative(0f, 1.57f, 0.72f, 2.97f, 1.85f, 3.88f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.63f, 0.78f)
                arcTo(5.99f, 5.99f, 0f, false, true, 7.8f, 2f)
                lineToRelative(-0.65f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(8f, 4f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(0.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(8.71f, 8f)
                lineToRelative(0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8f, 8.71f)
                lineToRelative(-0.65f, 0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(7.29f, 8f)
                lineToRelative(-0.64f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(0.65f, 0.64f)
                lineToRelative(0.65f, -0.64f)
                close()
            }
        }.build()
        return _ArrowSyncDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncDismiss16: ImageVector? = null
