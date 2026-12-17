package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.VialVirus: ImageVector
    get() {
        if (_VialVirus != null) {
            return _VialVirus!!
        }
        _VialVirus = ImageVector.Builder(
            name = "VialVirus",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(64f, 14.3f, 78.3f, 0f, 96f, 0f)
                lineTo(320f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(0f, 151.7f)
                curveToRelative(-18.5f, 0f, -37f, 7f, -51.1f, 21.1f)
                curveToRelative(-21.6f, 21.6f, -26.6f, 53.6f, -15f, 79.9f)
                curveToRelative(-26.9f, 10.4f, -45.9f, 36.6f, -45.9f, 67.1f)
                reflectiveCurveToRelative(19f, 56.7f, 45.9f, 67.1f)
                curveToRelative(-7.3f, 16.5f, -8f, 35.2f, -2.3f, 52.2f)
                curveToRelative(-13.4f, 5.7f, -28.2f, 8.8f, -43.6f, 8.8f)
                curveToRelative(-61.9f, 0f, -112f, -50.1f, -112f, -112f)
                lineTo(96f, 64f)
                curveTo(78.3f, 64f, 64f, 49.7f, 64f, 32f)
                close()
                moveToRelative(96f, 32f)
                lineToRelative(0f, 128f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, -128f)
                lineToRelative(-96f, 0f)
                close()
                moveTo(280f, 408f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                curveToRelative(28.8f, 0f, 43.2f, -34.8f, 22.9f, -55.2f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                curveToRelative(20.4f, 20.4f, 55.2f, 5.9f, 55.2f, -22.9f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                curveToRelative(0f, 28.8f, 34.8f, 43.2f, 55.2f, 22.9f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, 24.6f, 0f, 33.9f)
                curveToRelative(-20.4f, 20.4f, -5.9f, 55.2f, 22.9f, 55.2f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                curveToRelative(-28.8f, 0f, -43.2f, 34.8f, -22.9f, 55.2f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(-24.6f, 9.4f, -33.9f, 0f)
                curveToRelative(-20.4f, -20.4f, -55.2f, -5.9f, -55.2f, 22.9f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -28.8f, -34.8f, -43.2f, -55.2f, -22.9f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, -24.6f, 0f, -33.9f)
                curveToRelative(20.4f, -20.4f, 5.9f, -55.2f, -22.9f, -55.2f)
                close()
                moveToRelative(104f, -32f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveToRelative(88f, 40f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
            }
        }.build()
        return _VialVirus!!
    }

@Suppress("ObjectPropertyName")
private var _VialVirus: ImageVector? = null
