package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CheckDouble: ImageVector
    get() {
        if (_CheckDouble != null) {
            return _CheckDouble!!
        }
        _CheckDouble = ImageVector.Builder(
            name = "CheckDouble",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(249.9f, 66.8f)
                curveToRelative(10.4f, -14.3f, 7.2f, -34.3f, -7.1f, -44.7f)
                reflectiveCurveToRelative(-34.3f, -7.2f, -44.7f, 7.1f)
                lineToRelative(-106f, 145.7f)
                lineToRelative(-37.5f, -37.5f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(64f, 64f)
                curveToRelative(6.6f, 6.6f, 15.8f, 10f, 25.1f, 9.3f)
                reflectiveCurveToRelative(17.9f, -5.5f, 23.4f, -13.1f)
                lineToRelative(128f, -176f)
                close()
                moveToRelative(128f, 136f)
                curveToRelative(10.4f, -14.3f, 7.2f, -34.3f, -7.1f, -44.7f)
                reflectiveCurveToRelative(-34.3f, -7.2f, -44.7f, 7.1f)
                lineToRelative(-170f, 233.7f)
                lineToRelative(-69.5f, -69.5f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(96f, 96f)
                curveToRelative(6.6f, 6.6f, 15.8f, 10f, 25.1f, 9.3f)
                reflectiveCurveToRelative(17.9f, -5.5f, 23.4f, -13.1f)
                lineToRelative(192f, -264f)
                close()
            }
        }.build()
        return _CheckDouble!!
    }

@Suppress("ObjectPropertyName")
private var _CheckDouble: ImageVector? = null
