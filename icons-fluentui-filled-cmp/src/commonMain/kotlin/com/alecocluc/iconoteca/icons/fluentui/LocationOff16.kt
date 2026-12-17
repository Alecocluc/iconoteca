package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationOff16: ImageVector
    get() {
        if (_LocationOff16 != null) {
            return _LocationOff16!!
        }
        _LocationOff16 = ImageVector.Builder(
            name = "LocationOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-2.66f, -2.65f)
                curveToRelative(-0.81f, 0.94f, -1.67f, 1.76f, -2.33f, 2.34f)
                curveToRelative(-0.67f, 0.6f, -1.65f, 0.6f, -2.32f, 0f)
                curveTo(5.1f, 13.01f, 2f, 9.88f, 2f, 7f)
                curveToRelative(0f, -1.22f, 0.37f, -2.35f, 1f, -3.3f)
                lineTo(1.14f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(8f, 1f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                curveToRelative(0f, 1.2f, -0.54f, 2.44f, -1.29f, 3.59f)
                lineTo(9.86f, 7.74f)
                arcToRelative(2f, 2f, 0f, false, false, -2.6f, -2.6f)
                lineToRelative(-2.9f, -2.9f)
                arcTo(5.97f, 5.97f, 0f, false, true, 8f, 1f)
                close()
                moveTo(6.02f, 6.73f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, 2.25f, 2.25f)
                lineTo(6.02f, 6.73f)
                close()
            }
        }.build()
        return _LocationOff16!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOff16: ImageVector? = null
