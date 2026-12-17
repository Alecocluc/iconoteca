package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LandmarkFlag: ImageVector
    get() {
        if (_LandmarkFlag != null) {
            return _LandmarkFlag!!
        }
        _LandmarkFlag = ImageVector.Builder(
            name = "LandmarkFlag",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352f, -32f)
                lineTo(240f, -32f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 144f)
                lineToRelative(-176f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, 224f)
                lineToRelative(-51.2f, 38.4f)
                curveTo(4.7f, 460.4f, 0f, 469.9f, 0f, 480f)
                curveTo(0f, 497.7f, 14.3f, 512f, 32f, 512f)
                lineToRelative(448f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                curveToRelative(0f, -10.1f, -4.7f, -19.6f, -12.8f, -25.6f)
                lineToRelative(-51.2f, -38.4f)
                lineToRelative(0f, -224f)
                lineToRelative(16f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(80f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                close()
                moveToRelative(48f, 224f)
                lineToRelative(0f, 224f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -224f)
                lineToRelative(64f, 0f)
                close()
                moveToRelative(-112f, 0f)
                lineToRelative(0f, 224f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -224f)
                lineToRelative(64f, 0f)
                close()
                moveToRelative(-112f, 0f)
                lineToRelative(0f, 224f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -224f)
                lineToRelative(64f, 0f)
                close()
            }
        }.build()
        return _LandmarkFlag!!
    }

@Suppress("ObjectPropertyName")
private var _LandmarkFlag: ImageVector? = null
