package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSyncCheckmark24: ImageVector
    get() {
        if (_ArrowSyncCheckmark24 != null) {
            return _ArrowSyncCheckmark24!!
        }
        _ArrowSyncCheckmark24 = ImageVector.Builder(
            name = "ArrowSyncCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.4f, 6.23f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.9f, -1.2f)
                arcToRelative(8.74f, 8.74f, 0f, false, true, -4.58f, 15.7f)
                lineToRelative(0.75f, 0.74f)
                lineToRelative(0.07f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, 0.98f)
                lineToRelative(-2f, -2f)
                lineToRelative(-0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.07f, -0.98f)
                lineToRelative(0.33f, -0.33f)
                arcToRelative(7.29f, 7.29f, 0f, false, false, 2.06f, 0.06f)
                arcToRelative(7.25f, 7.25f, 0f, false, false, 3.6f, -12.97f)
                close()
                moveToRelative(-5.87f, -3.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(2f, 2f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-0.33f, 0.33f)
                arcToRelative(7.3f, 7.3f, 0f, false, false, -2.06f, -0.06f)
                arcTo(7.25f, 7.25f, 0f, false, false, 7.4f, 17.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.96f, 1.15f)
                arcToRelative(8.75f, 8.75f, 0f, false, true, 4.85f, -15.47f)
                lineToRelative(-0.75f, -0.75f)
                close()
                moveToRelative(4.5f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineTo(11f, 12.94f)
                lineToRelative(-0.97f, -0.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(3.5f, -3.5f)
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
        return _ArrowSyncCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncCheckmark24: ImageVector? = null
