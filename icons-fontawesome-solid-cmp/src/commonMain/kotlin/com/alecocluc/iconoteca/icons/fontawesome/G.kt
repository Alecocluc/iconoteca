package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.G: ImageVector
    get() {
        if (_G != null) {
            return _G!!
        }
        _G = ImageVector.Builder(
            name = "G",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 96f)
                curveTo(135.6f, 96f, 64f, 167.6f, 64f, 256f)
                reflectiveCurveToRelative(71.6f, 160f, 160f, 160f)
                curveToRelative(77.4f, 0f, 142f, -55f, 156.8f, -128f)
                lineTo(256f, 288f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(144f, 0f)
                curveToRelative(25.8f, 0f, 49.6f, 21.4f, 47.2f, 50.6f)
                curveToRelative(-9.5f, 115f, -105.8f, 205.4f, -223.2f, 205.4f)
                curveToRelative(-123.7f, 0f, -224f, -100.3f, -224f, -224f)
                reflectiveCurveTo(100.3f, 32f, 224f, 32f)
                curveToRelative(57.4f, 0f, 109.7f, 21.6f, 149.3f, 57f)
                curveToRelative(13.2f, 11.8f, 14.3f, 32f, 2.5f, 45.2f)
                reflectiveCurveToRelative(-32f, 14.3f, -45.2f, 2.5f)
                curveTo(302.3f, 111.4f, 265f, 96f, 224f, 96f)
                close()
            }
        }.build()
        return _G!!
    }

@Suppress("ObjectPropertyName")
private var _G: ImageVector? = null
