package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HouseChimneyCrack: ImageVector
    get() {
        if (_HouseChimneyCrack != null) {
            return _HouseChimneyCrack!!
        }
        _HouseChimneyCrack = ImageVector.Builder(
            name = "HouseChimneyCrack",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.2f, 8.6f)
                curveToRelative(12.3f, -11.4f, 31.3f, -11.4f, 43.5f, 0f)
                lineTo(368f, 92.3f)
                lineTo(368f, 80f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 101.5f)
                lineToRelative(37.8f, 35.1f)
                curveToRelative(9.6f, 9f, 12.8f, 22.9f, 8f, 35.1f)
                reflectiveCurveTo(493.2f, 272f, 480f, 272f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-105.6f, 0f)
                lineToRelative(-38.4f, -64f)
                lineToRelative(80.8f, -67.3f)
                curveToRelative(7.8f, -6.5f, 7.6f, -18.6f, -0.4f, -24.9f)
                lineTo(218.6f, 263.2f)
                curveToRelative(-14.6f, -11.5f, -33.8f, 7f, -22.8f, 22f)
                lineTo(256f, 368f)
                lineTo(170.5f, 439.2f)
                curveToRelative(-6.1f, 5f, -7.5f, 13.8f, -3.5f, 20.5f)
                lineToRelative(31.3f, 52.2f)
                lineToRelative(-86.4f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -176f)
                lineToRelative(-16f, 0f)
                curveToRelative(-13.2f, 0f, -25f, -8.1f, -29.8f, -20.3f)
                reflectiveCurveToRelative(-1.6f, -26.2f, 8f, -35.1f)
                lineToRelative(224f, -208f)
                close()
            }
        }.build()
        return _HouseChimneyCrack!!
    }

@Suppress("ObjectPropertyName")
private var _HouseChimneyCrack: ImageVector? = null
