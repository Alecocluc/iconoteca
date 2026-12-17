package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.KitchenSet: ImageVector
    get() {
        if (_KitchenSet != null) {
            return _KitchenSet!!
        }
        _KitchenSet = ImageVector.Builder(
            name = "KitchenSet",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 144f)
                arcToRelative(96f, 96f, 0f, true, false, -192f, 0f)
                arcToRelative(96f, 96f, 0f, true, false, 192f, 0f)
                close()
                moveToRelative(44.4f, 32f)
                curveTo(269.9f, 240.1f, 212.5f, 288f, 144f, 288f)
                curveTo(64.5f, 288f, 0f, 223.5f, 0f, 144f)
                reflectiveCurveTo(64.5f, 0f, 144f, 0f)
                curveToRelative(68.5f, 0f, 125.9f, 47.9f, 140.4f, 112f)
                lineToRelative(71.8f, 0f)
                curveToRelative(8.8f, -9.8f, 21.6f, -16f, 35.8f, -16f)
                lineToRelative(104f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                reflectiveCurveToRelative(-21.5f, 48f, -48f, 48f)
                lineToRelative(-104f, 0f)
                curveToRelative(-14.2f, 0f, -27f, -6.2f, -35.8f, -16f)
                lineToRelative(-71.8f, 0f)
                close()
                moveTo(144f, 80f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, 128f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, -128f)
                close()
                moveTo(400f, 240f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 8f)
                lineToRelative(96f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-240f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
                moveTo(288f, 464f)
                lineToRelative(0f, -112f)
                lineToRelative(224f, 0f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-128f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                close()
                moveTo(48f, 320f)
                lineToRelative(128f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                reflectiveCurveToRelative(-21.5f, 48f, -48f, 48f)
                lineToRelative(-16f, 0f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                close()
                moveToRelative(128f, 64f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                reflectiveCurveToRelative(-7.2f, -16f, -16f, -16f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(16f, 0f)
                close()
                moveTo(24f, 464f)
                lineToRelative(176f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(24f, 512f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
            }
        }.build()
        return _KitchenSet!!
    }

@Suppress("ObjectPropertyName")
private var _KitchenSet: ImageVector? = null
