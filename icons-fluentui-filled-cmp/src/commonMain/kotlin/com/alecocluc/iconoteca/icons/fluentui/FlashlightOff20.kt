package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlashlightOff20: ImageVector
    get() {
        if (_FlashlightOff20 != null) {
            return _FlashlightOff20!!
        }
        _FlashlightOff20 = ImageVector.Builder(
            name = "FlashlightOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(16.8f, 11.4f)
                lineToRelative(-1.08f, 1.09f)
                lineTo(7.5f, 4.3f)
                lineToRelative(1.09f, -1.1f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 0f)
                lineTo(16.8f, 8.6f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.82f)
                close()
                moveTo(6.8f, 9f)
                lineTo(11f, 13.2f)
                lineToRelative(-4.09f, 4.1f)
                arcToRelative(2f, 2f, 0f, false, true, -2.82f, 0f)
                lineTo(2.7f, 15.9f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.82f)
                lineTo(6.79f, 9f)
                close()
                moveToRelative(0.06f, 4.85f)
                lineToRelative(1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _FlashlightOff20!!
    }

@Suppress("ObjectPropertyName")
private var _FlashlightOff20: ImageVector? = null
