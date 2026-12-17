package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSyncOff20: ImageVector
    get() {
        if (_ArrowSyncOff20 != null) {
            return _ArrowSyncOff20!!
        }
        _ArrowSyncOff20 = ImageVector.Builder(
            name = "ArrowSyncOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.89f, 3.75f)
                arcToRelative(6.24f, 6.24f, 0f, false, false, -3.12f, 0.9f)
                lineTo(5.68f, 3.56f)
                arcToRelative(7.73f, 7.73f, 0f, false, true, 3.67f, -1.28f)
                lineToRelative(-0.59f, -0.59f)
                arcTo(0.75f, 0.75f, 0f, false, true, 9.82f, 0.63f)
                lineToRelative(2.12f, 2.12f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(9.82f, 5.93f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineTo(9.9f, 3.75f)
                close()
                moveTo(4.18f, 4.88f)
                arcToRelative(7.75f, 7.75f, 0f, false, false, 1.18f, 11.33f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.9f, -1.2f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -1.02f, -9.06f)
                lineToRelative(8.81f, 8.8f)
                arcToRelative(6.23f, 6.23f, 0f, false, true, -3.94f, 1.5f)
                lineToRelative(1.13f, -1.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.07f)
                lineTo(8.06f, 16.2f)
                curveToRelative(-0.3f, 0.29f, -0.3f, 0.76f, 0f, 1.06f)
                lineToRelative(2.12f, 2.12f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-0.59f, -0.59f)
                arcToRelative(7.72f, 7.72f, 0f, false, false, 4.47f, -1.9f)
                lineToRelative(2.03f, 2.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.03f, 2.03f)
                close()
                moveToRelative(11.17f, 8.35f)
                lineToRelative(1.09f, 1.09f)
                arcToRelative(7.75f, 7.75f, 0f, false, false, -1.8f, -10.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.9f, 1.2f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 1.6f, 8.24f)
                close()
            }
        }.build()
        return _ArrowSyncOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncOff20: ImageVector? = null
