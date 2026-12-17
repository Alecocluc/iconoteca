package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RoadCircleExclamation: ImageVector
    get() {
        if (_RoadCircleExclamation != null) {
            return _RoadCircleExclamation!!
        }
        _RoadCircleExclamation = ImageVector.Builder(
            name = "RoadCircleExclamation",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 32f)
                lineToRelative(-76.3f, 0f)
                curveToRelative(-29.4f, 0f, -55.1f, 20.1f, -62.1f, 48.6f)
                lineTo(65.4f, 420.5f)
                curveTo(57.9f, 450.7f, 80.8f, 480f, 112f, 480f)
                lineToRelative(209.4f, 0f)
                curveToRelative(-11.2f, -24.4f, -17.4f, -51.4f, -17.4f, -80f)
                curveToRelative(0f, -28.6f, 6.2f, -55.7f, 17.4f, -80f)
                curveToRelative(-0.5f, 0f, -1f, 0f, -1.5f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 49f)
                curveToRelative(35.2f, -39.9f, 86.7f, -65f, 144f, -65f)
                curveToRelative(9f, 0f, 17.8f, 0.6f, 26.5f, 1.8f)
                lineToRelative(-32f, -129.2f)
                curveTo(483.4f, 52.1f, 457.8f, 32f, 428.3f, 32f)
                lineToRelative(-76.4f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                close()
                moveTo(496f, 544f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, -288f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, 288f)
                close()
                moveToRelative(0f, -100f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, 40f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, -40f)
                close()
                moveToRelative(0f, -140f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                reflectiveCurveToRelative(-16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                close()
            }
        }.build()
        return _RoadCircleExclamation!!
    }

@Suppress("ObjectPropertyName")
private var _RoadCircleExclamation: ImageVector? = null
