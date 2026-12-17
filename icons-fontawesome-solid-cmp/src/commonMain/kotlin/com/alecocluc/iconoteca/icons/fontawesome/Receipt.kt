package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Receipt: ImageVector
    get() {
        if (_Receipt != null) {
            return _Receipt!!
        }
        _Receipt = ImageVector.Builder(
            name = "Receipt",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2.2f)
                curveTo(22.5f, -1.7f, 32.5f, -0.3f, 39.6f, 5.8f)
                lineTo(80f, 40.4f)
                lineTo(120.4f, 5.8f)
                curveToRelative(9f, -7.7f, 22.3f, -7.7f, 31.2f, 0f)
                lineTo(192f, 40.4f)
                lineTo(232.4f, 5.8f)
                curveToRelative(9f, -7.7f, 22.2f, -7.7f, 31.2f, 0f)
                lineTo(304f, 40.4f)
                lineTo(344.4f, 5.8f)
                curveToRelative(7.1f, -6.1f, 17.1f, -7.5f, 25.6f, -3.6f)
                reflectiveCurveTo(384f, 14.6f, 384f, 24f)
                lineToRelative(0f, 464f)
                curveToRelative(0f, 9.4f, -5.5f, 17.9f, -14f, 21.8f)
                reflectiveCurveToRelative(-18.5f, 2.5f, -25.6f, -3.6f)
                lineToRelative(-40.4f, -34.6f)
                lineToRelative(-40.4f, 34.6f)
                curveToRelative(-9f, 7.7f, -22.2f, 7.7f, -31.2f, 0f)
                lineToRelative(-40.4f, -34.6f)
                lineToRelative(-40.4f, 34.6f)
                curveToRelative(-9f, 7.7f, -22.3f, 7.7f, -31.2f, 0f)
                lineTo(80f, 471.6f)
                lineTo(39.6f, 506.2f)
                curveToRelative(-7.1f, 6.1f, -17.1f, 7.5f, -25.6f, 3.6f)
                reflectiveCurveTo(0f, 497.4f, 0f, 488f)
                lineTo(0f, 24f)
                curveTo(0f, 14.6f, 5.5f, 6.1f, 14f, 2.2f)
                close()
                moveTo(104f, 136f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(176f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-176f, 0f)
                close()
                moveTo(80f, 352f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(176f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-176f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                close()
                moveToRelative(24f, -120f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(176f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-176f, 0f)
                close()
            }
        }.build()
        return _Receipt!!
    }

@Suppress("ObjectPropertyName")
private var _Receipt: ImageVector? = null
