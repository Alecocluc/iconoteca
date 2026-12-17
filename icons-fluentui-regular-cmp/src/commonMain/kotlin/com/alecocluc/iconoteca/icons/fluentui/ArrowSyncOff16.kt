package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSyncOff16: ImageVector
    get() {
        if (_ArrowSyncOff16 != null) {
            return _ArrowSyncOff16!!
        }
        _ArrowSyncOff16 = ImageVector.Builder(
            name = "ArrowSyncOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.42f, 4.13f)
                arcToRelative(5.98f, 5.98f, 0f, false, false, 0.8f, 8.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, -0.78f)
                arcToRelative(4.99f, 4.99f, 0f, false, true, -0.72f, -7.04f)
                lineToRelative(7.03f, 7.03f)
                arcTo(4.98f, 4.98f, 0f, false, true, 8.21f, 13f)
                lineToRelative(0.64f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(8.2f, 14f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, 3.67f, -1.42f)
                lineToRelative(2.28f, 2.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.27f, 2.28f)
                close()
                moveToRelative(9.01f, 6.18f)
                lineToRelative(0.74f, 0.74f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, -1.4f, -7.71f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.62f, 0.78f)
                arcToRelative(4.99f, 4.99f, 0f, false, true, 1.28f, 6.2f)
                close()
                moveTo(4.95f, 2.83f)
                lineToRelative(0.74f, 0.74f)
                arcTo(4.97f, 4.97f, 0f, false, true, 7.79f, 3f)
                lineToRelative(-0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineTo(7.85f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(7.8f, 2f)
                curveToRelative(-1.04f, 0.04f, -2f, 0.34f, -2.85f, 0.83f)
                close()
            }
        }.build()
        return _ArrowSyncOff16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncOff16: ImageVector? = null
