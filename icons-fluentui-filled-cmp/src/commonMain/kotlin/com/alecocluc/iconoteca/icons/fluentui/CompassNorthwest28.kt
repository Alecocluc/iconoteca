package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CompassNorthwest28: ImageVector
    get() {
        if (_CompassNorthwest28 != null) {
            return _CompassNorthwest28!!
        }
        _CompassNorthwest28 = ImageVector.Builder(
            name = "CompassNorthwest28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 26f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(-0.42f, -8.7f)
                arcToRelative(5f, 5f, 0f, false, true, -2.88f, -2.88f)
                lineTo(8.78f, 9.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.65f, -0.65f)
                lineToRelative(5f, 1.92f)
                arcToRelative(5f, 5f, 0f, false, true, 2.87f, 2.88f)
                lineToRelative(1.92f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.65f, 0.64f)
                lineToRelative(-5f, -1.92f)
                close()
            }
        }.build()
        return _CompassNorthwest28!!
    }

@Suppress("ObjectPropertyName")
private var _CompassNorthwest28: ImageVector? = null
