package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSyncOff20: ImageVector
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
                moveTo(11.41f, 3.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.71f)
                lineTo(9.3f, 0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(-1.3f, 0.07f, -2.6f, 0.48f, -3.73f, 1.23f)
                lineToRelative(0.73f, 0.73f)
                arcToRelative(6.49f, 6.49f, 0f, false, true, 3.55f, -0.98f)
                lineTo(8.59f, 5.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.12f, -2.11f)
                close()
                moveTo(4.35f, 5.06f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 1.16f, 10.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, -0.8f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -1.04f, -9.44f)
                lineToRelative(9.16f, 9.17f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -4.37f, 1.56f)
                lineToRelative(1.55f, -1.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-2.12f, 2.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.71f)
                lineToRelative(2.12f, 2.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1f, -1f)
                arcToRelative(7.47f, 7.47f, 0f, false, false, 4.53f, -1.85f)
                lineToRelative(2.2f, 2.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.2f, 2.21f)
                close()
                moveTo(15.3f, 4.7f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0.96f, 9.44f)
                lineToRelative(-0.73f, -0.73f)
                arcTo(6.5f, 6.5f, 0f, false, false, 13.9f, 4.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.6f, -0.8f)
                curveToRelative(0.29f, 0.21f, 0.56f, 0.45f, 0.81f, 0.7f)
                close()
            }
        }.build()
        return _ArrowSyncOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncOff20: ImageVector? = null
