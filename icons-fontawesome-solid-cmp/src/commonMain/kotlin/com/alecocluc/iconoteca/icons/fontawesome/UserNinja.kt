package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserNinja: ImageVector
    get() {
        if (_UserNinja != null) {
            return _UserNinja!!
        }
        _UserNinja = ImageVector.Builder(
            name = "UserNinja",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352f, 128f)
                curveToRelative(0f, 70.7f, -57.3f, 128f, -128f, 128f)
                curveToRelative(-57.2f, 0f, -105.6f, -37.5f, -122f, -89.3f)
                curveToRelative(-1.1f, 1.3f, -2.2f, 2.6f, -3.5f, 3.8f)
                curveToRelative(-15.8f, 15.8f, -38.8f, 20.7f, -53.6f, 22.1f)
                curveToRelative(-8.1f, 0.8f, -14.6f, -5.7f, -13.8f, -13.8f)
                curveToRelative(1.4f, -14.7f, 6.3f, -37.8f, 22.1f, -53.6f)
                curveToRelative(5.8f, -5.8f, 12.6f, -10.1f, 19.6f, -13.4f)
                curveToRelative(-7f, -3.2f, -13.8f, -7.6f, -19.6f, -13.4f)
                curveToRelative(-15.8f, -15.8f, -20.7f, -38.8f, -22.1f, -53.6f)
                curveToRelative(-0.8f, -8.1f, 5.7f, -14.6f, 13.8f, -13.8f)
                curveToRelative(14.7f, 1.4f, 37.8f, 6.3f, 53.6f, 22.1f)
                curveToRelative(4.8f, 4.8f, 8.7f, 10.4f, 11.7f, 16.1f)
                curveToRelative(21.3f, -41.2f, 64.3f, -69.4f, 113.8f, -69.4f)
                curveToRelative(70.7f, 0f, 128f, 57.3f, 128f, 128f)
                close()
                moveTo(144f, 112f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(128f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                reflectiveCurveToRelative(-7.2f, -16f, -16f, -16f)
                lineTo(160f, 96f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                close()
                moveToRelative(-1.4f, 211f)
                lineToRelative(67f, 50.2f)
                curveToRelative(8.5f, 6.4f, 20.3f, 6.4f, 28.8f, 0f)
                lineToRelative(67f, -50.2f)
                curveToRelative(6.5f, -4.9f, 15.2f, -6.2f, 22.6f, -2.8f)
                curveToRelative(61.4f, 28.2f, 104.1f, 90.2f, 104.1f, 162.1f)
                curveToRelative(0f, 16.4f, -13.3f, 29.7f, -29.7f, 29.7f)
                lineTo(45.7f, 512f)
                curveToRelative(-16.4f, 0f, -29.7f, -13.3f, -29.7f, -29.7f)
                curveToRelative(0f, -72f, 42.7f, -134f, 104.1f, -162.1f)
                curveToRelative(7.4f, -3.4f, 16.1f, -2.1f, 22.6f, 2.8f)
                close()
            }
        }.build()
        return _UserNinja!!
    }

@Suppress("ObjectPropertyName")
private var _UserNinja: ImageVector? = null
