package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HouseFlag: ImageVector
    get() {
        if (_HouseFlag != null) {
            return _HouseFlag!!
        }
        _HouseFlag = ImageVector.Builder(
            name = "HouseFlag",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(472f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, 288f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -448f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveTo(283.5f, 59.1f)
                lineToRelative(100.5f, 96.9f)
                lineToRelative(0f, 356f)
                lineToRelative(-256f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -144f)
                lineToRelative(-19.9f, 0f)
                curveToRelative(-15.5f, 0f, -28.1f, -12.6f, -28.1f, -28.1f)
                curveToRelative(0f, -7.6f, 3.1f, -14.9f, 8.6f, -20.2f)
                lineTo(228.5f, 59.1f)
                curveTo(235.9f, 52f, 245.7f, 48f, 256f, 48f)
                reflectiveCurveToRelative(20.1f, 4f, 27.5f, 11.1f)
                close()
                moveTo(232f, 256f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineToRelative(-48f, 0f)
                close()
            }
        }.build()
        return _HouseFlag!!
    }

@Suppress("ObjectPropertyName")
private var _HouseFlag: ImageVector? = null
