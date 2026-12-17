package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSyncDismiss24: ImageVector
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
                moveTo(16.27f, 6.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.03f, -1.08f)
                arcToRelative(8.74f, 8.74f, 0f, false, true, -4.58f, 15.68f)
                lineToRelative(0.75f, 0.75f)
                lineToRelative(0.07f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, 0.98f)
                lineToRelative(-2f, -2f)
                lineToRelative(-0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.07f, -0.98f)
                lineToRelative(0.31f, -0.31f)
                arcToRelative(7.27f, 7.27f, 0f, false, false, 5.55f, -13.04f)
                close()
                moveToRelative(-3f, -1.28f)
                arcTo(7.27f, 7.27f, 0f, false, false, 7.5f, 17.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.05f)
                arcToRelative(8.75f, 8.75f, 0f, false, true, 4.85f, -15.47f)
                lineToRelative(-0.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(2f, 2f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-0.31f, 0.31f)
                close()
                moveToRelative(-3.8f, 4.63f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineTo(12f, 10.94f)
                lineToRelative(1.47f, -1.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineTo(13.06f, 12f)
                lineToRelative(1.47f, 1.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(12f, 13.06f)
                lineToRelative(-1.47f, 1.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineTo(10.94f, 12f)
                lineToRelative(-1.47f, -1.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(12f, 18f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
            }
        }.build()
        return _ArrowSyncDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncDismiss24: ImageVector? = null
