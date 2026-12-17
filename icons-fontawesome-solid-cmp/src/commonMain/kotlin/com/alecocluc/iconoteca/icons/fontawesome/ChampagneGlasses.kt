package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChampagneGlasses: ImageVector
    get() {
        if (_ChampagneGlasses != null) {
            return _ChampagneGlasses!!
        }
        _ChampagneGlasses = ImageVector.Builder(
            name = "ChampagneGlasses",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(155.6f, 17.3f)
                curveTo(163f, 3f, 179.9f, -3.6f, 195f, 1.9f)
                lineToRelative(125f, 45.6f)
                lineToRelative(125f, -45.6f)
                curveToRelative(15.1f, -5.5f, 32f, 1.1f, 39.4f, 15.4f)
                lineToRelative(78.8f, 152.9f)
                curveToRelative(28.8f, 55.8f, 10.3f, 122.3f, -38.5f, 156.6f)
                lineToRelative(31.3f, 86.2f)
                lineToRelative(41f, -15f)
                curveToRelative(16.6f, -6f, 35f, 2.5f, 41f, 19.1f)
                reflectiveCurveToRelative(-2.5f, 35f, -19.1f, 41f)
                curveToRelative(-47.4f, 17.3f, -94.8f, 34.5f, -142.2f, 51.8f)
                curveToRelative(-16.6f, 6.1f, -35f, -2.5f, -41f, -19.1f)
                reflectiveCurveToRelative(2.5f, -35f, 19.1f, -41f)
                lineToRelative(41f, -15f)
                lineToRelative(-31.3f, -86.2f)
                curveToRelative(-59.4f, 5.2f, -116.2f, -33.9f, -130f, -95.2f)
                lineToRelative(-14.6f, -64.7f)
                lineToRelative(-14.6f, 64.7f)
                curveToRelative(-13.8f, 61.3f, -70.6f, 100.4f, -130f, 95.2f)
                lineToRelative(-31.3f, 86.2f)
                lineToRelative(41f, 15f)
                curveToRelative(16.6f, 6.1f, 25.2f, 24.4f, 19.1f, 41f)
                reflectiveCurveToRelative(-24.4f, 25.2f, -41f, 19.1f)
                curveToRelative(-47.4f, -17.3f, -94.8f, -34.6f, -142.2f, -51.8f)
                curveToRelative(-16.6f, -6.1f, -25.2f, -24.4f, -19.1f, -41f)
                reflectiveCurveTo(26.3f, 392f, 42.9f, 398f)
                lineToRelative(41f, 15f)
                lineToRelative(31.3f, -86.2f)
                curveTo(66.5f, 292.5f, 48.1f, 226f, 76.9f, 170.2f)
                lineTo(155.6f, 17.3f)
                close()
                moveToRelative(44f, 54.4f)
                lineToRelative(-27.2f, 52.8f)
                lineToRelative(89.2f, 32.5f)
                lineToRelative(13.1f, -57.9f)
                lineToRelative(-75.1f, -27.4f)
                close()
                moveToRelative(240.9f, 0f)
                lineToRelative(-75.1f, 27.4f)
                lineToRelative(13.1f, 57.9f)
                lineToRelative(89.2f, -32.5f)
                lineToRelative(-27.2f, -52.8f)
                close()
            }
        }.build()
        return _ChampagneGlasses!!
    }

@Suppress("ObjectPropertyName")
private var _ChampagneGlasses: ImageVector? = null
