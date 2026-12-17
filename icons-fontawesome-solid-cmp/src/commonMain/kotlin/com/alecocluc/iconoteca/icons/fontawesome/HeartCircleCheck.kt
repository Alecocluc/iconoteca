package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HeartCircleCheck: ImageVector
    get() {
        if (_HeartCircleCheck != null) {
            return _HeartCircleCheck!!
        }
        _HeartCircleCheck = ImageVector.Builder(
            name = "HeartCircleCheck",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(241f, 87.1f)
                lineToRelative(15f, 20.7f)
                lineToRelative(15f, -20.7f)
                curveTo(296f, 52.5f, 336.2f, 32f, 378.9f, 32f)
                curveTo(452.4f, 32f, 512f, 91.6f, 512f, 165.1f)
                lineToRelative(0f, 2.6f)
                curveToRelative(0f, 17.6f, -3.4f, 35.6f, -9.5f, 53.7f)
                curveToRelative(-21.8f, -8.6f, -45.6f, -13.4f, -70.5f, -13.4f)
                curveToRelative(-106f, 0f, -192f, 86f, -192f, 192f)
                curveToRelative(0f, 28.5f, 6.2f, 55.6f, 17.4f, 80f)
                curveToRelative(-0.5f, 0f, -0.9f, 0f, -1.4f, 0f)
                curveToRelative(-15.5f, 0f, -30.8f, -4.6f, -43.1f, -14.1f)
                curveToRelative(-73f, -55.7f, -212.9f, -186f, -212.9f, -298.2f)
                lineToRelative(0f, -2.6f)
                curveTo(0f, 91.6f, 59.6f, 32f, 133.1f, 32f)
                curveTo(175.8f, 32f, 216f, 52.5f, 241f, 87.1f)
                close()
                moveTo(288f, 400f)
                arcToRelative(144f, 144f, 0f, true, true, 288f, 0f)
                arcToRelative(144f, 144f, 0f, true, true, -288f, 0f)
                close()
                moveToRelative(201.4f, -60.9f)
                curveToRelative(-7.1f, -5.2f, -17.2f, -3.6f, -22.4f, 3.5f)
                lineToRelative(-53f, 72.9f)
                lineToRelative(-26.8f, -26.8f)
                curveToRelative(-6.2f, -6.2f, -16.4f, -6.2f, -22.6f, 0f)
                reflectiveCurveToRelative(-6.2f, 16.4f, 0f, 22.6f)
                lineToRelative(40f, 40f)
                curveToRelative(3.3f, 3.3f, 7.9f, 5f, 12.6f, 4.6f)
                reflectiveCurveToRelative(8.9f, -2.8f, 11.7f, -6.5f)
                lineToRelative(64f, -88f)
                curveToRelative(5.2f, -7.1f, 3.6f, -17.2f, -3.5f, -22.3f)
                close()
            }
        }.build()
        return _HeartCircleCheck!!
    }

@Suppress("ObjectPropertyName")
private var _HeartCircleCheck: ImageVector? = null
