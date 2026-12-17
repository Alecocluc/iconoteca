package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Tractor: ImageVector
    get() {
        if (_Tractor != null) {
            return _Tractor!!
        }
        _Tractor = ImageVector.Builder(
            name = "Tractor",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 96f)
                lineToRelative(0f, 96f)
                lineToRelative(133.4f, 0f)
                lineToRelative(-57.6f, -96f)
                lineToRelative(-75.8f, 0f)
                close()
                moveTo(96f, 223f)
                lineTo(96f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(107.8f, 0f)
                curveToRelative(22.5f, 0f, 43.3f, 11.8f, 54.9f, 31.1f)
                lineToRelative(77.4f, 128.9f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -72f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 72f)
                lineToRelative(48f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 41.5f)
                curveToRelative(0f, 14.2f, -6.3f, 27.8f, -17.3f, 36.9f)
                lineToRelative(-35f, 29.2f)
                curveToRelative(26.5f, 15.2f, 44.3f, 43.7f, 44.3f, 76.4f)
                curveToRelative(0f, 48.6f, -39.4f, 88f, -88f, 88f)
                reflectiveCurveToRelative(-88f, -39.4f, -88f, -88f)
                curveToRelative(0f, -14.4f, 3.5f, -28f, 9.6f, -40f)
                lineToRelative(-101.2f, 0f)
                curveToRelative(-3f, 13.4f, -7.9f, 26f, -14.4f, 37.7f)
                curveToRelative(7.7f, 9.4f, 7.2f, 23.4f, -1.6f, 32.2f)
                lineToRelative(-22.6f, 22.6f)
                curveToRelative(-8.8f, 8.8f, -22.7f, 9.3f, -32.2f, 1.6f)
                curveToRelative(-9.3f, 5.2f, -19.3f, 9.3f, -29.8f, 12.3f)
                curveToRelative(-1.2f, 12.1f, -11.4f, 21.6f, -23.9f, 21.6f)
                lineToRelative(-32f, 0f)
                curveToRelative(-12.4f, 0f, -22.7f, -9.5f, -23.9f, -21.6f)
                curveToRelative(-10.5f, -3f, -20.4f, -7.2f, -29.8f, -12.3f)
                curveToRelative(-9.4f, 7.7f, -23.4f, 7.2f, -32.2f, -1.6f)
                lineTo(35.5f, 453.8f)
                curveToRelative(-8.8f, -8.8f, -9.3f, -22.7f, -1.6f, -32.2f)
                curveToRelative(-5.2f, -9.3f, -9.3f, -19.3f, -12.3f, -29.8f)
                curveToRelative(-12.1f, -1.2f, -21.6f, -11.4f, -21.6f, -23.9f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -12.4f, 9.5f, -22.7f, 21.6f, -23.9f)
                curveToRelative(3f, -10.5f, 7.2f, -20.4f, 12.3f, -29.8f)
                curveToRelative(-7.7f, -9.4f, -7.2f, -23.4f, 1.6f, -32.2f)
                lineToRelative(22.6f, -22.6f)
                curveToRelative(8.8f, -8.8f, 22.7f, -9.3f, 32.2f, -1.6f)
                curveToRelative(1.9f, -1f, 3.7f, -2f, 5.7f, -3f)
                close()
                moveToRelative(64f, 65f)
                arcToRelative(64f, 64f, 0f, true, false, 0f, 128f)
                arcToRelative(64f, 64f, 0f, true, false, 0f, -128f)
                close()
                moveTo(440f, 424f)
                arcToRelative(40f, 40f, 0f, true, false, 80f, 0f)
                arcToRelative(40f, 40f, 0f, true, false, -80f, 0f)
                close()
            }
        }.build()
        return _Tractor!!
    }

@Suppress("ObjectPropertyName")
private var _Tractor: ImageVector? = null
