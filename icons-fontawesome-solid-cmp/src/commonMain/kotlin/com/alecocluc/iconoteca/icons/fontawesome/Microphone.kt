package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Microphone: ImageVector
    get() {
        if (_Microphone != null) {
            return _Microphone!!
        }
        _Microphone = ImageVector.Builder(
            name = "Microphone",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 0f)
                curveTo(139f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                reflectiveCurveToRelative(96f, -43f, 96f, -96f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                close()
                moveTo(48f, 184f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveTo(0f, 170.7f, 0f, 184f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 97.9f, 73.3f, 178.7f, 168f, 190.5f)
                lineToRelative(0f, 49.5f)
                lineToRelative(-48f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(144f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -49.5f)
                curveToRelative(94.7f, -11.8f, 168f, -92.6f, 168f, -190.5f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 79.5f, -64.5f, 144f, -144f, 144f)
                reflectiveCurveTo(48f, 303.5f, 48f, 224f)
                lineToRelative(0f, -40f)
                close()
            }
        }.build()
        return _Microphone!!
    }

@Suppress("ObjectPropertyName")
private var _Microphone: ImageVector? = null
