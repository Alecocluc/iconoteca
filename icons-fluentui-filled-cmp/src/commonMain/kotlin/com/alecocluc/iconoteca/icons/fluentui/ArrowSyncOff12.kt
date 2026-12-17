package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSyncOff12: ImageVector
    get() {
        if (_ArrowSyncOff12 != null) {
            return _ArrowSyncOff12!!
        }
        _ArrowSyncOff12 = ImageVector.Builder(
            name = "ArrowSyncOff12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.77f, 3.48f)
                arcToRelative(4.08f, 4.08f, 0f, false, false, 0.05f, 5.11f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.93f, -0.76f)
                arcToRelative(2.89f, 2.89f, 0f, false, true, -0.12f, -3.5f)
                lineToRelative(4.04f, 4.04f)
                curveToRelative(-0.35f, 0.25f, -0.75f, 0.42f, -1.18f, 0.49f)
                lineToRelative(0.18f, -0.19f)
                arcToRelative(0.6f, 0.6f, 0f, true, false, -0.84f, -0.84f)
                lineTo(4.58f, 9.08f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0f, 0.84f)
                lineToRelative(1.25f, 1.25f)
                arcToRelative(0.6f, 0.6f, 0f, true, false, 0.84f, -0.84f)
                lineToRelative(-0.24f, -0.25f)
                curveToRelative(0.78f, -0.08f, 1.5f, -0.39f, 2.1f, -0.85f)
                lineToRelative(1.62f, 1.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-9f, -9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.62f, 1.63f)
                close()
                moveTo(8.82f, 6.7f)
                lineToRelative(0.94f, 0.94f)
                arcToRelative(4.09f, 4.09f, 0f, false, false, -0.79f, -4.46f)
                arcToRelative(0.6f, 0.6f, 0f, true, false, -0.87f, 0.82f)
                arcToRelative(2.89f, 2.89f, 0f, false, true, 0.72f, 2.7f)
                close()
                moveTo(4.36f, 2.24f)
                lineToRelative(1.87f, 1.87f)
                lineToRelative(1.2f, -1.19f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0f, -0.84f)
                lineTo(6.16f, 0.83f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.84f, 0.84f)
                lineToRelative(0.24f, 0.25f)
                curveToRelative(-0.42f, 0.05f, -0.83f, 0.16f, -1.2f, 0.32f)
                close()
            }
        }.build()
        return _ArrowSyncOff12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncOff12: ImageVector? = null
