package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Stethoscope: ImageVector
    get() {
        if (_Stethoscope != null) {
            return _Stethoscope!!
        }
        _Stethoscope = ImageVector.Builder(
            name = "Stethoscope",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 48f)
                curveTo(32f, 21.5f, 53.5f, 0f, 80f, 0f)
                lineToRelative(48f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                reflectiveCurveToRelative(96f, -43f, 96f, -96f)
                lineToRelative(0f, -128f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveTo(238.3f, 0f, 256f, 0f)
                lineToRelative(48f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 77.4f, -55f, 142f, -128f, 156.8f)
                lineToRelative(0f, 19.2f)
                curveToRelative(0f, 61.9f, 50.1f, 112f, 112f, 112f)
                reflectiveCurveToRelative(112f, -50.1f, 112f, -112f)
                lineToRelative(0f, -85.5f)
                curveToRelative(-37.3f, -13.2f, -64f, -48.7f, -64f, -90.5f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                reflectiveCurveToRelative(96f, 43f, 96f, 96f)
                curveToRelative(0f, 41.8f, -26.7f, 77.4f, -64f, 90.5f)
                lineToRelative(0f, 85.5f)
                curveToRelative(0f, 97.2f, -78.8f, 176f, -176f, 176f)
                reflectiveCurveTo(160f, 465.2f, 160f, 368f)
                lineToRelative(0f, -19.2f)
                curveTo(87f, 334f, 32f, 269.4f, 32f, 192f)
                lineTo(32f, 48f)
                close()
                moveTo(480f, 224f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
            }
        }.build()
        return _Stethoscope!!
    }

@Suppress("ObjectPropertyName")
private var _Stethoscope: ImageVector? = null
