package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HeartCircleXmark: ImageVector
    get() {
        if (_HeartCircleXmark != null) {
            return _HeartCircleXmark!!
        }
        _HeartCircleXmark = ImageVector.Builder(
            name = "HeartCircleXmark",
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
                moveTo(432f, 256f)
                arcToRelative(144f, 144f, 0f, true, true, 0f, 288f)
                arcToRelative(144f, 144f, 0f, true, true, 0f, -288f)
                close()
                moveToRelative(59.3f, 107.3f)
                curveToRelative(6.2f, -6.2f, 6.2f, -16.4f, 0f, -22.6f)
                reflectiveCurveToRelative(-16.4f, -6.2f, -22.6f, 0f)
                lineToRelative(-36.7f, 36.7f)
                lineToRelative(-36.7f, -36.7f)
                curveToRelative(-6.2f, -6.2f, -16.4f, -6.2f, -22.6f, 0f)
                reflectiveCurveToRelative(-6.2f, 16.4f, 0f, 22.6f)
                lineToRelative(36.7f, 36.7f)
                lineToRelative(-36.7f, 36.7f)
                curveToRelative(-6.2f, 6.2f, -6.2f, 16.4f, 0f, 22.6f)
                reflectiveCurveToRelative(16.4f, 6.2f, 22.6f, 0f)
                lineToRelative(36.7f, -36.7f)
                lineToRelative(36.7f, 36.7f)
                curveToRelative(6.2f, 6.2f, 16.4f, 6.2f, 22.6f, 0f)
                reflectiveCurveToRelative(6.2f, -16.4f, 0f, -22.6f)
                lineToRelative(-36.7f, -36.7f)
                lineToRelative(36.7f, -36.7f)
                close()
            }
        }.build()
        return _HeartCircleXmark!!
    }

@Suppress("ObjectPropertyName")
private var _HeartCircleXmark: ImageVector? = null
