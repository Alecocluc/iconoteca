package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Truck: ImageVector
    get() {
        if (_Truck != null) {
            return _Truck!!
        }
        _Truck = ImageVector.Builder(
            name = "Truck",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 80f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 288f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(3.3f, 0f)
                curveToRelative(10.4f, -36.9f, 44.4f, -64f, 84.7f, -64f)
                reflectiveCurveToRelative(74.2f, 27.1f, 84.7f, 64f)
                lineToRelative(102.6f, 0f)
                curveToRelative(4.9f, -17.4f, 15.1f, -32.7f, 28.7f, -43.9f)
                lineTo(368f, 96f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineTo(64f, 80f)
                close()
                moveToRelative(3.3f, 368f)
                lineTo(64f, 448f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(288f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 32f)
                lineToRelative(55.4f, 0f)
                curveToRelative(17f, 0f, 33.3f, 6.7f, 45.3f, 18.7f)
                lineToRelative(40.6f, 40.6f)
                curveToRelative(12f, 12f, 18.7f, 28.3f, 18.7f, 45.3f)
                lineTo(576f, 384f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-3.3f, 0f)
                curveToRelative(-10.4f, 36.9f, -44.4f, 64f, -84.7f, 64f)
                reflectiveCurveToRelative(-74.2f, -27.1f, -84.7f, -64f)
                lineToRelative(-102.6f, 0f)
                curveToRelative(-10.4f, 36.9f, -44.4f, 64f, -84.7f, 64f)
                reflectiveCurveToRelative(-74.2f, -27.1f, -84.7f, -64f)
                close()
                moveTo(416f, 256f)
                lineToRelative(112f, 0f)
                lineToRelative(0f, -23.4f)
                curveToRelative(0f, -4.2f, -1.7f, -8.3f, -4.7f, -11.3f)
                lineToRelative(-40.6f, -40.6f)
                curveToRelative(-3f, -3f, -7.1f, -4.7f, -11.3f, -4.7f)
                lineToRelative(-55.4f, 0f)
                lineToRelative(0f, 80f)
                close()
                moveToRelative(0f, 48f)
                lineToRelative(0f, 32.4f)
                curveToRelative(2.6f, -0.2f, 5.3f, -0.4f, 8f, -0.4f)
                curveToRelative(40.3f, 0f, 74.2f, 27.1f, 84.7f, 64f)
                lineToRelative(3.3f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -80f)
                lineToRelative(-112f, 0f)
                close()
                moveTo(152f, 464f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, -80f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 80f)
                close()
                moveToRelative(272f, 0f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, -80f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 80f)
                close()
            }
        }.build()
        return _Truck!!
    }

@Suppress("ObjectPropertyName")
private var _Truck: ImageVector? = null
