package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Virus: ImageVector
    get() {
        if (_Virus != null) {
            return _Virus!!
        }
        _Virus = ImageVector.Builder(
            name = "Virus",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(296f, 40f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                reflectiveCurveToRelative(-40f, 17.9f, -40f, 40f)
                curveToRelative(0f, 44.1f, -53.3f, 66.1f, -84.5f, 35f)
                curveToRelative(-15.6f, -15.6f, -40.9f, -15.6f, -56.6f, 0f)
                reflectiveCurveToRelative(-15.6f, 40.9f, 0f, 56.6f)
                curveToRelative(31.2f, 31.2f, 9.1f, 84.5f, -35f, 84.5f)
                curveToRelative(-22.1f, 0f, -40f, 17.9f, -40f, 40f)
                reflectiveCurveToRelative(17.9f, 40f, 40f, 40f)
                curveToRelative(44.1f, 0f, 66.1f, 53.3f, 35f, 84.5f)
                curveToRelative(-15.6f, 15.6f, -15.6f, 40.9f, 0f, 56.6f)
                reflectiveCurveToRelative(40.9f, 15.6f, 56.6f, 0f)
                curveToRelative(31.2f, -31.2f, 84.5f, -9.1f, 84.5f, 35f)
                curveToRelative(0f, 22.1f, 17.9f, 40f, 40f, 40f)
                reflectiveCurveToRelative(40f, -17.9f, 40f, -40f)
                curveToRelative(0f, -44.1f, 53.3f, -66.1f, 84.5f, -35f)
                curveToRelative(15.6f, 15.6f, 40.9f, 15.6f, 56.6f, 0f)
                reflectiveCurveToRelative(15.6f, -40.9f, 0f, -56.6f)
                curveToRelative(-31.2f, -31.2f, -9.1f, -84.5f, 35f, -84.5f)
                curveToRelative(22.1f, 0f, 40f, -17.9f, 40f, -40f)
                reflectiveCurveToRelative(-17.9f, -40f, -40f, -40f)
                curveToRelative(-44.1f, 0f, -66.1f, -53.3f, -35f, -84.5f)
                curveToRelative(15.6f, -15.6f, 15.6f, -40.9f, 0f, -56.6f)
                reflectiveCurveToRelative(-40.9f, -15.6f, -56.6f, 0f)
                curveTo(349.3f, 106.1f, 296f, 84.1f, 296f, 40f)
                close()
                moveTo(160f, 224f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveToRelative(160f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _Virus!!
    }

@Suppress("ObjectPropertyName")
private var _Virus: ImageVector? = null
