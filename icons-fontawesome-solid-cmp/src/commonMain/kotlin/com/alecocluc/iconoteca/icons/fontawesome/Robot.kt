package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Robot: ImageVector
    get() {
        if (_Robot != null) {
            return _Robot!!
        }
        _Robot = ImageVector.Builder(
            name = "Robot",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352f, 0f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveTo(288f, -17.7f, 288f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-96f, 0f)
                curveToRelative(-53f, 0f, -96f, 43f, -96f, 96f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                lineToRelative(256f, 0f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -64f)
                close()
                moveTo(160f, 368f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(32f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-32f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                close()
                moveToRelative(120f, 0f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(32f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-32f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                close()
                moveToRelative(120f, 0f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(32f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-32f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                close()
                moveTo(224f, 176f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, 96f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, -96f)
                close()
                moveToRelative(144f, 48f)
                arcToRelative(48f, 48f, 0f, true, true, 96f, 0f)
                arcToRelative(48f, 48f, 0f, true, true, -96f, 0f)
                close()
                moveTo(64f, 224f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveTo(0f, 206.3f, 0f, 224f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -96f)
                close()
                moveToRelative(544f, -32f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
            }
        }.build()
        return _Robot!!
    }

@Suppress("ObjectPropertyName")
private var _Robot: ImageVector? = null
