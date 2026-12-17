package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RoadBridge: ImageVector
    get() {
        if (_RoadBridge != null) {
            return _RoadBridge!!
        }
        _RoadBridge = ImageVector.Builder(
            name = "RoadBridge",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                lineToRelative(208f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-24f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(24f, 0f)
                lineToRelative(0f, 129.3f)
                curveToRelative(-45.4f, 7.6f, -80f, 47.1f, -80f, 94.7f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -94f)
                curveToRelative(0f, -38.8f, -26.4f, -72.6f, -64f, -82f)
                lineToRelative(0f, -112f)
                lineToRelative(40f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-8f, 0f)
                curveTo(14.3f, 96f, 0f, 81.7f, 0f, 64f)
                reflectiveCurveTo(14.3f, 32f, 32f, 32f)
                close()
                moveTo(88f, 96f)
                lineToRelative(0f, 64f)
                lineToRelative(80f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-80f, 0f)
                close()
                moveTo(336f, 32f)
                lineToRelative(72f, 0f)
                lineToRelative(0f, 72f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -72f)
                lineToRelative(72f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 352f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-72f, 0f)
                lineToRelative(0f, -72f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 72f)
                lineToRelative(-72f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -352f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                close()
                moveToRelative(96f, 160f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                close()
            }
        }.build()
        return _RoadBridge!!
    }

@Suppress("ObjectPropertyName")
private var _RoadBridge: ImageVector? = null
