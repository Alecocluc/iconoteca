package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationOff20: ImageVector
    get() {
        if (_LocationOff20 != null) {
            return _LocationOff20!!
        }
        _LocationOff20 = ImageVector.Builder(
            name = "LocationOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-3.06f, -3.05f)
                lineToRelative(-0.27f, 0.27f)
                lineToRelative(-2.43f, 2.37f)
                arcToRelative(2f, 2f, 0f, false, true, -2.64f, 0.12f)
                lineToRelative(-0.14f, -0.12f)
                lineToRelative(-2.04f, -1.99f)
                lineToRelative(-1.52f, -1.5f)
                arcToRelative(7f, 7f, 0f, false, true, -0.78f, -8.97f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(3.5f, 1.37f)
                arcToRelative(7f, 7f, 0f, false, true, 9.83f, 9.84f)
                lineToRelative(-3.25f, -3.25f)
                arcTo(2.49f, 2.49f, 0f, false, false, 10f, 6.5f)
                curveToRelative(-0.4f, 0f, -0.78f, 0.1f, -1.12f, 0.26f)
                lineTo(5.64f, 3.52f)
                close()
                moveTo(7.6f, 8.3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.4f, 3.2f)
                curveToRelative(0.24f, 0f, 0.47f, -0.04f, 0.7f, -0.1f)
                lineTo(7.6f, 8.3f)
                close()
            }
        }.build()
        return _LocationOff20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOff20: ImageVector? = null
