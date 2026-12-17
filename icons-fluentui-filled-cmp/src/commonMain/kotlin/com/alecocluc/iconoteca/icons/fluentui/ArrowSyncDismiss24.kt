package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSyncDismiss24: ImageVector
    get() {
        if (_ArrowSyncDismiss24 != null) {
            return _ArrowSyncDismiss24!!
        }
        _ArrowSyncDismiss24 = ImageVector.Builder(
            name = "ArrowSyncDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 5.18f)
                curveToRelative(-0.25f, 0.33f, -0.19f, 0.8f, 0.14f, 1.05f)
                arcToRelative(7.24f, 7.24f, 0f, false, true, -3.6f, 12.98f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(7.33f, 7.33f, 0f, false, true, -2.05f, -0.07f)
                lineToRelative(-0.34f, 0.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.07f, 0.98f)
                lineToRelative(0.07f, 0.08f)
                lineToRelative(2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.13f, -0.98f)
                lineToRelative(-0.07f, -0.08f)
                lineToRelative(-0.75f, -0.75f)
                arcTo(8.75f, 8.75f, 0f, false, false, 17.3f, 5.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.05f, 0.14f)
                close()
                moveToRelative(-5.72f, -3.71f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(0.75f, 0.75f)
                arcToRelative(8.75f, 8.75f, 0f, false, false, -4.85f, 15.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.96f, -1.16f)
                arcTo(7.23f, 7.23f, 0f, false, true, 11.2f, 4.8f)
                lineToRelative(-0.01f, 0.01f)
                arcToRelative(7.32f, 7.32f, 0f, false, true, 2.05f, 0.07f)
                lineToRelative(0.34f, -0.34f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                close()
                moveTo(18f, 12f)
                arcToRelative(6f, 6f, 0f, true, true, -12f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-7.47f, -2.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(10.94f, 12f)
                lineToRelative(-1.47f, 1.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineTo(12f, 13.06f)
                lineToRelative(1.47f, 1.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(13.06f, 12f)
                lineToRelative(1.47f, -1.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineTo(12f, 10.94f)
                lineToRelative(-1.47f, -1.47f)
                close()
            }
        }.build()
        return _ArrowSyncDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncDismiss24: ImageVector? = null
