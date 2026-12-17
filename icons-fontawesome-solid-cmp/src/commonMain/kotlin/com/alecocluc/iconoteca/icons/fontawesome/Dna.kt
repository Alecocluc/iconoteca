package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Dna: ImageVector
    get() {
        if (_Dna != null) {
            return _Dna!!
        }
        _Dna = ImageVector.Builder(
            name = "Dna",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                curveToRelative(0f, 57.8f, -24.4f, 104.8f, -57.4f, 144.5f)
                curveToRelative(-24.1f, 28.9f, -53.8f, 55.1f, -83.6f, 79.5f)
                curveToRelative(29.8f, 24.5f, 59.5f, 50.6f, 83.6f, 79.5f)
                curveToRelative(33f, 39.6f, 57.4f, 86.7f, 57.4f, 144.5f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineTo(64f, 480f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveTo(0f, 497.7f, 0f, 480f)
                curveTo(0f, 422.2f, 24.4f, 375.2f, 57.4f, 335.5f)
                curveTo(81.5f, 306.6f, 111.2f, 280.5f, 141f, 256f)
                curveTo(111.2f, 231.5f, 81.5f, 205.4f, 57.4f, 176.5f)
                curveTo(24.4f, 136.8f, 0f, 89.8f, 0f, 32f)
                curveTo(0f, 14.3f, 14.3f, 0f, 32f, 0f)
                reflectiveCurveTo(64f, 14.3f, 64f, 32f)
                lineToRelative(256f, 0f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveTo(283.5f, 384f)
                lineToRelative(-182.9f, 0f)
                curveToRelative(-8.2f, 10.5f, -15.1f, 21.1f, -20.6f, 32f)
                lineToRelative(224.2f, 0f)
                curveToRelative(-5.6f, -10.9f, -12.5f, -21.5f, -20.6f, -32f)
                close()
                moveTo(238f, 336f)
                curveToRelative(-14.3f, -13f, -29.8f, -25.8f, -46f, -39f)
                curveToRelative(-16.2f, 13.1f, -31.7f, 26f, -46f, 39f)
                lineToRelative(92f, 0f)
                close()
                moveTo(100.5f, 128f)
                lineToRelative(182.9f, 0f)
                curveToRelative(8.2f, -10.5f, 15.1f, -21.1f, 20.6f, -32f)
                lineTo(79.9f, 96f)
                curveToRelative(5.6f, 10.9f, 12.5f, 21.5f, 20.6f, 32f)
                close()
                moveTo(146f, 176f)
                curveToRelative(14.3f, 13f, 29.8f, 25.8f, 46f, 39f)
                curveToRelative(16.2f, -13.1f, 31.7f, -26f, 46f, -39f)
                lineToRelative(-92f, 0f)
                close()
            }
        }.build()
        return _Dna!!
    }

@Suppress("ObjectPropertyName")
private var _Dna: ImageVector? = null
