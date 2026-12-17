package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Capricorn: ImageVector
    get() {
        if (_Capricorn != null) {
            return _Capricorn!!
        }
        _Capricorn = ImageVector.Builder(
            name = "Capricorn",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 32f)
                curveToRelative(79.5f, 0f, 144f, 64.5f, 144f, 144f)
                lineToRelative(0f, 65.2f)
                curveToRelative(18.8f, -10.9f, 40.7f, -17.2f, 64f, -17.2f)
                curveToRelative(70.7f, 0f, 128f, 57.3f, 128f, 128f)
                reflectiveCurveTo(518.7f, 480f, 448f, 480f)
                curveToRelative(-35.8f, 0f, -68.2f, -14.7f, -91.4f, -38.4f)
                curveToRelative(-28.8f, 42.5f, -77.4f, 70.4f, -132.6f, 70.4f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                lineToRelative(0f, -176f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                reflectiveCurveToRelative(-80f, 35.8f, -80f, 80f)
                lineToRelative(0f, 208f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveTo(14.3f, 32f, 32f, 32f)
                curveTo(72.6f, 32f, 108.8f, 51f, 132.2f, 80.5f)
                curveTo(158.6f, 50.7f, 197.1f, 32f, 240f, 32f)
                close()
                moveTo(448f, 288f)
                arcToRelative(64f, 64f, 0f, true, false, 0f, 128f)
                arcToRelative(64f, 64f, 0f, true, false, 0f, -128f)
                close()
            }
        }.build()
        return _Capricorn!!
    }

@Suppress("ObjectPropertyName")
private var _Capricorn: ImageVector? = null
