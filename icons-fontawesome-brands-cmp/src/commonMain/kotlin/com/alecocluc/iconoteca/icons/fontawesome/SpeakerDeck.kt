package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SpeakerDeck: ImageVector
    get() {
        if (_SpeakerDeck != null) {
            return _SpeakerDeck!!
        }
        _SpeakerDeck = ImageVector.Builder(
            name = "SpeakerDeck",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.9f, 296f)
                lineTo(100f, 296f)
                curveToRelative(-26.5f, 0f, -52f, -10.5f, -70.7f, -29.3f)
                reflectiveCurveTo(0f, 222.5f, 0f, 196f)
                reflectiveCurveTo(10.5f, 144f, 29.3f, 125.3f)
                reflectiveCurveTo(73.5f, 96f, 100f, 96f)
                lineToRelative(132.8f, 0f)
                curveToRelative(10.6f, 0f, 20.8f, 4.2f, 28.3f, 11.7f)
                reflectiveCurveToRelative(11.7f, 17.7f, 11.7f, 28.3f)
                reflectiveCurveToRelative(-4.2f, 20.8f, -11.7f, 28.3f)
                reflectiveCurveToRelative(-17.7f, 11.7f, -28.3f, 11.7f)
                lineTo(98f, 176f)
                curveToRelative(-26.5f, 0f, -26.4f, 40f, 0f, 40f)
                lineToRelative(113.8f, 0f)
                curveToRelative(26.5f, 0f, 52f, 10.5f, 70.7f, 29.3f)
                reflectiveCurveToRelative(29.3f, 44.2f, 29.3f, 70.7f)
                reflectiveCurveToRelative(-10.5f, 52f, -29.3f, 70.7f)
                reflectiveCurveToRelative(-44.2f, 29.3f, -70.7f, 29.3f)
                lineTo(40f, 416f)
                curveToRelative(-10.6f, 0f, -20.8f, -4.2f, -28.3f, -11.7f)
                reflectiveCurveTo(0f, 386.6f, 0f, 376f)
                reflectiveCurveTo(4.2f, 355.2f, 11.7f, 347.7f)
                reflectiveCurveTo(29.4f, 336f, 40f, 336f)
                lineToRelative(173.9f, 0f)
                curveToRelative(26.5f, 0f, 26.5f, -40f, 0f, -40f)
                close()
                moveTo(298f, 416f)
                curveToRelative(13.5f, -9.2f, 25f, -21f, 33.8f, -34.7f)
                reflectiveCurveToRelative(14.7f, -29.2f, 17.3f, -45.3f)
                lineToRelative(64.6f, 0f)
                curveToRelative(2.6f, 0f, 5.2f, -0.6f, 7.6f, -1.6f)
                reflectiveCurveToRelative(4.6f, -2.5f, 6.4f, -4.4f)
                reflectiveCurveToRelative(3.3f, -4.1f, 4.2f, -6.5f)
                reflectiveCurveToRelative(1.5f, -5f, 1.4f, -7.6f)
                lineToRelative(0f, -120f)
                curveToRelative(0f, -2.6f, -0.5f, -5.2f, -1.4f, -7.6f)
                reflectiveCurveToRelative(-2.4f, -4.6f, -4.2f, -6.5f)
                reflectiveCurveToRelative(-4f, -3.3f, -6.4f, -4.4f)
                reflectiveCurveToRelative(-5f, -1.6f, -7.6f, -1.6f)
                lineToRelative(-117.2f, 0f)
                curveToRelative(9.7f, -11.1f, 15f, -25.3f, 15f, -40f)
                reflectiveCurveToRelative(-5.3f, -28.9f, -15f, -40f)
                lineToRelative(136.9f, 0f)
                curveToRelative(43.4f, 0f, 78.6f, 35.8f, 78.6f, 80f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 44.2f, -35.2f, 80f, -78.6f, 80f)
                lineTo(298f, 416f)
                close()
            }
        }.build()
        return _SpeakerDeck!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerDeck: ImageVector? = null
