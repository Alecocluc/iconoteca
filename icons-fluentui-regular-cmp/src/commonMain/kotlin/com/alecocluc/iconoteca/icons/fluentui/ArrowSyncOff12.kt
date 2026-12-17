package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSyncOff12: ImageVector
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
                moveTo(2.84f, 3.55f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, 0.06f, 4.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.78f, -0.63f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -0.13f, -3.64f)
                lineToRelative(4.19f, 4.19f)
                curveToRelative(-0.44f, 0.3f, -0.96f, 0.5f, -1.53f, 0.54f)
                lineToRelative(0.4f, -0.39f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, -0.7f)
                lineTo(4.65f, 9.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineTo(5.9f, 11.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.4f, -0.4f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, 2.25f, -0.84f)
                lineToRelative(1.7f, 1.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.71f)
                lineToRelative(-9f, -9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.69f, 1.7f)
                close()
                moveTo(8.9f, 6.78f)
                lineToRelative(0.78f, 0.78f)
                arcToRelative(3.99f, 3.99f, 0f, false, false, -0.78f, -4.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.72f, 0.68f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 0.72f, 2.85f)
                close()
                moveTo(4.44f, 2.32f)
                lineToRelative(1.72f, 1.72f)
                lineToRelative(1.2f, -1.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineTo(6.1f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.4f, 0.4f)
                curveToRelative(-0.48f, 0.03f, -0.94f, 0.14f, -1.36f, 0.32f)
                close()
            }
        }.build()
        return _ArrowSyncOff12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncOff12: ImageVector? = null
