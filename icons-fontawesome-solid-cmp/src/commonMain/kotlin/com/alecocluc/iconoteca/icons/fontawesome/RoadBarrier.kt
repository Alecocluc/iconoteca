package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RoadBarrier: ImageVector
    get() {
        if (_RoadBarrier != null) {
            return _RoadBarrier!!
        }
        _RoadBarrier = ImageVector.Builder(
            name = "RoadBarrier",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                curveTo(14.3f, 32f, 0f, 46.3f, 0f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineTo(64f, 266.3f)
                lineTo(149.2f, 96f)
                lineTo(64f, 96f)
                lineTo(64f, 64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
                moveTo(405.2f, 96f)
                lineToRelative(-74.3f, 0f)
                lineToRelative(-5.4f, 10.7f)
                lineToRelative(-90.6f, 181.3f)
                lineToRelative(74.3f, 0f)
                lineToRelative(5.4f, -10.7f)
                lineToRelative(90.6f, -181.3f)
                close()
                moveTo(362.8f, 288f)
                lineToRelative(74.3f, 0f)
                lineToRelative(5.4f, -10.7f)
                lineToRelative(90.6f, -181.3f)
                lineToRelative(-74.3f, 0f)
                lineToRelative(-5.4f, 10.7f)
                lineToRelative(-90.6f, 181.3f)
                close()
                moveTo(202.8f, 96f)
                lineToRelative(-5.4f, 10.7f)
                lineToRelative(-90.6f, 181.3f)
                lineToRelative(74.3f, 0f)
                lineToRelative(5.4f, -10.7f)
                lineToRelative(90.6f, -181.3f)
                lineToRelative(-74.3f, 0f)
                close()
                moveToRelative(288f, 192f)
                lineToRelative(85.2f, 0f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -384f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 53.7f)
                lineToRelative(-85.2f, 170.3f)
                close()
            }
        }.build()
        return _RoadBarrier!!
    }

@Suppress("ObjectPropertyName")
private var _RoadBarrier: ImageVector? = null
