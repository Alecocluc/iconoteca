package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HouseChimneyUser: ImageVector
    get() {
        if (_HouseChimneyUser != null) {
            return _HouseChimneyUser!!
        }
        _HouseChimneyUser = ImageVector.Builder(
            name = "HouseChimneyUser",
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
                lineToRelative(-288f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -176f)
                lineToRelative(-16f, 0f)
                curveToRelative(-13.2f, 0f, -25f, -8.1f, -29.8f, -20.3f)
                reflectiveCurveToRelative(-1.6f, -26.2f, 8f, -35.1f)
                lineToRelative(224f, -208f)
                close()
                moveTo(312f, 256f)
                arcToRelative(56f, 56f, 0f, true, false, -112f, 0f)
                arcToRelative(56f, 56f, 0f, true, false, 112f, 0f)
                close()
                moveTo(144f, 432f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(192f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                lineToRelative(-64f, 0f)
                curveToRelative(-44.2f, 0f, -80f, 35.8f, -80f, 80f)
                close()
            }
        }.build()
        return _HouseChimneyUser!!
    }

@Suppress("ObjectPropertyName")
private var _HouseChimneyUser: ImageVector? = null
