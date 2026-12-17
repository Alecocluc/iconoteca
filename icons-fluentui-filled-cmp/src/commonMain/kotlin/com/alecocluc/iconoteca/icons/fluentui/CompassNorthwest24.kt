package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CompassNorthwest24: ImageVector
    get() {
        if (_CompassNorthwest24 != null) {
            return _CompassNorthwest24!!
        }
        _CompassNorthwest24 = ImageVector.Builder(
            name = "CompassNorthwest24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveTo(8.56f, 7.43f)
                arcToRelative(0.88f, 0.88f, 0f, false, false, -1.13f, 1.13f)
                lineToRelative(1.5f, 3.97f)
                arcToRelative(4.38f, 4.38f, 0f, false, false, 2.54f, 2.53f)
                lineToRelative(3.97f, 1.5f)
                arcToRelative(0.88f, 0.88f, 0f, false, false, 1.13f, -1.12f)
                lineToRelative(-1.51f, -3.96f)
                arcToRelative(4.38f, 4.38f, 0f, false, false, -2.53f, -2.54f)
                lineToRelative(-3.97f, -1.5f)
                close()
            }
        }.build()
        return _CompassNorthwest24!!
    }

@Suppress("ObjectPropertyName")
private var _CompassNorthwest24: ImageVector? = null
