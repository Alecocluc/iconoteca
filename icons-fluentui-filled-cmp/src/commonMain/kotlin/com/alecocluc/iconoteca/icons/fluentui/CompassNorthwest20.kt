package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CompassNorthwest20: ImageVector
    get() {
        if (_CompassNorthwest20 != null) {
            return _CompassNorthwest20!!
        }
        _CompassNorthwest20 = ImageVector.Builder(
            name = "CompassNorthwest20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveTo(7.32f, 6.32f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, 1f)
                lineToRelative(1.5f, 3.26f)
                curveToRelative(0.33f, 0.7f, 0.9f, 1.27f, 1.6f, 1.6f)
                lineToRelative(3.26f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1f, -1f)
                lineToRelative(-1.5f, -3.26f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -1.6f, -1.6f)
                lineToRelative(-3.26f, -1.5f)
                close()
            }
        }.build()
        return _CompassNorthwest20!!
    }

@Suppress("ObjectPropertyName")
private var _CompassNorthwest20: ImageVector? = null
