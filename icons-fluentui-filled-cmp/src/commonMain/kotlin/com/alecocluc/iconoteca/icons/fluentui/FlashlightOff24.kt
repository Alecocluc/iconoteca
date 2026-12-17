package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlashlightOff24: ImageVector
    get() {
        if (_FlashlightOff24 != null) {
            return _FlashlightOff24!!
        }
        _FlashlightOff24 = ImageVector.Builder(
            name = "FlashlightOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(19.06f, 15f)
                lineToRelative(1.4f, -1.4f)
                curveToRelative(0.89f, -0.89f, 0.89f, -2.31f, 0f, -3.2f)
                lineTo(13.6f, 3.54f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.18f, 0f)
                lineTo(9f, 4.93f)
                lineTo(19.06f, 15f)
                close()
                moveTo(13f, 16.06f)
                lineTo(7.94f, 11f)
                lineToRelative(-4.91f, 4.9f)
                curveToRelative(-0.88f, 0.89f, -0.88f, 2.31f, 0f, 3.2f)
                lineToRelative(1.88f, 1.87f)
                curveToRelative(0.88f, 0.88f, 2.3f, 0.88f, 3.18f, 0f)
                lineToRelative(4.91f, -4.9f)
                close()
                moveToRelative(-3.47f, -0.53f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                close()
            }
        }.build()
        return _FlashlightOff24!!
    }

@Suppress("ObjectPropertyName")
private var _FlashlightOff24: ImageVector? = null
