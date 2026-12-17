package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CompassNorthwest16: ImageVector
    get() {
        if (_CompassNorthwest16 != null) {
            return _CompassNorthwest16!!
        }
        _CompassNorthwest16 = ImageVector.Builder(
            name = "CompassNorthwest16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveTo(5.81f, 4.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 0.98f)
                lineToRelative(1.05f, 2.54f)
                curveToRelative(0.33f, 0.8f, 0.97f, 1.44f, 1.77f, 1.77f)
                lineToRelative(2.54f, 1.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.98f, -0.98f)
                lineToRelative(-1.05f, -2.54f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -1.77f, -1.78f)
                lineTo(5.81f, 4.83f)
                close()
            }
        }.build()
        return _CompassNorthwest16!!
    }

@Suppress("ObjectPropertyName")
private var _CompassNorthwest16: ImageVector? = null
