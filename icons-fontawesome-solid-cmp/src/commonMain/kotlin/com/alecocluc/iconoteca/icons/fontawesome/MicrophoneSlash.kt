package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MicrophoneSlash: ImageVector
    get() {
        if (_MicrophoneSlash != null) {
            return _MicrophoneSlash!!
        }
        _MicrophoneSlash = ImageVector.Builder(
            name = "MicrophoneSlash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, -0.3f, 7f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineTo(424.7f, 358.8f)
                curveTo(458.9f, 324.2f, 480f, 276.6f, 480f, 224f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 39.3f, -15.7f, 74.9f, -41.3f, 100.9f)
                lineTo(356.8f, 291f)
                curveTo(373.6f, 273.7f, 384f, 250f, 384f, 224f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                reflectiveCurveToRelative(-96f, 43f, -96f, 96f)
                lineToRelative(0f, 30.2f)
                lineToRelative(-151f, -151f)
                close()
                moveToRelative(298.3f, 434f)
                lineToRelative(-41.4f, -41.4f)
                curveToRelative(-3.3f, 0.2f, -6.5f, 0.3f, -9.8f, 0.3f)
                curveToRelative(-79.5f, 0f, -144f, -64.5f, -144f, -144f)
                lineToRelative(0f, -10.2f)
                lineToRelative(-43.6f, -43.6f)
                curveToRelative(-2.8f, 3.9f, -4.4f, 8.7f, -4.4f, 13.8f)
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
                curveToRelative(9.3f, -1.2f, 18.4f, -3f, 27.3f, -5.4f)
                close()
            }
        }.build()
        return _MicrophoneSlash!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneSlash: ImageVector? = null
