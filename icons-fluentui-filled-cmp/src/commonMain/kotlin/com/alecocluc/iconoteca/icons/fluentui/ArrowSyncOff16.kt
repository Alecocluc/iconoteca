package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSyncOff16: ImageVector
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
                arcToRelative(5.98f, 5.98f, 0f, false, false, 0.74f, 8.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.96f, -1.15f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, -0.64f, -6.27f)
                lineToRelative(6.33f, 6.33f)
                curveToRelative(-0.62f, 0.5f, -1.38f, 0.83f, -2.21f, 0.94f)
                lineToRelative(0.43f, -0.43f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-1.75f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.06f)
                lineToRelative(1.75f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineToRelative(-0.5f, -0.5f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, 3.34f, -1.39f)
                lineToRelative(2.28f, 2.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.27f, 2.28f)
                close()
                moveToRelative(3.55f, -0.16f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.2f, 0.67f)
                lineToRelative(0.59f, 0.6f)
                curveToRelative(0.23f, 0.04f, 0.49f, -0.03f, 0.67f, -0.21f)
                lineToRelative(1.75f, -1.75f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineTo(8.03f, 0.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(0.5f, 0.5f)
                curveToRelative(-0.92f, 0.07f, -1.77f, 0.36f, -2.52f, 0.8f)
                lineToRelative(1.11f, 1.1f)
                curveToRelative(0.42f, -0.19f, 0.87f, -0.33f, 1.34f, -0.39f)
                lineToRelative(-0.43f, 0.43f)
                close()
                moveToRelative(5.1f, 5.97f)
                lineToRelative(1.1f, 1.1f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, -1.33f, -7.65f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.96f, 1.15f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, 1.18f, 5.4f)
                close()
            }
        }.build()
        return _ArrowSyncOff16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncOff16: ImageVector? = null
