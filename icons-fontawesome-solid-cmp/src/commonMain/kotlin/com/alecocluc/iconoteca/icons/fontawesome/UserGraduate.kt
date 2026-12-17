package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserGraduate: ImageVector
    get() {
        if (_UserGraduate != null) {
            return _UserGraduate!!
        }
        _UserGraduate = ImageVector.Builder(
            name = "UserGraduate",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(241.3f, -13f)
                curveToRelative(-11.4f, -2.3f, -23.1f, -2.3f, -34.5f, 0f)
                lineTo(19.3f, 24.5f)
                curveTo(8.1f, 26.7f, 0f, 36.6f, 0f, 48f)
                curveTo(0f, 58.3f, 6.5f, 67.3f, 16f, 70.6f)
                lineTo(16f, 144f)
                lineTo(0.3f, 222.6f)
                curveToRelative(-0.2f, 0.9f, -0.3f, 1.9f, -0.3f, 2.9f)
                curveToRelative(0f, 8f, 6.5f, 14.6f, 14.6f, 14.6f)
                lineToRelative(34.9f, 0f)
                curveToRelative(8f, 0f, 14.6f, -6.5f, 14.6f, -14.6f)
                curveToRelative(0f, -1f, -0.1f, -1.9f, -0.3f, -2.9f)
                lineTo(48f, 144f)
                lineTo(48f, 77.3f)
                lineTo(96f, 86.9f)
                lineTo(96f, 144f)
                curveToRelative(0f, 70.7f, 57.3f, 128f, 128f, 128f)
                reflectiveCurveToRelative(128f, -57.3f, 128f, -128f)
                lineToRelative(0f, -57.1f)
                lineToRelative(76.7f, -15.3f)
                curveTo(439.9f, 69.3f, 448f, 59.4f, 448f, 48f)
                reflectiveCurveToRelative(-8.1f, -21.3f, -19.3f, -23.5f)
                lineTo(241.3f, -13f)
                close()
                moveTo(224f, 224f)
                curveToRelative(-44.2f, 0f, -80f, -35.8f, -80f, -80f)
                lineToRelative(160f, 0f)
                curveToRelative(0f, 44.2f, -35.8f, 80f, -80f, 80f)
                close()
                moveTo(120.1f, 320.1f)
                curveTo(58.7f, 348.3f, 16f, 410.3f, 16f, 482.3f)
                curveTo(16f, 498.7f, 29.3f, 512f, 45.7f, 512f)
                lineToRelative(154.3f, 0f)
                lineToRelative(0f, -146f)
                lineToRelative(-57.4f, -43f)
                curveToRelative(-6.5f, -4.9f, -15.2f, -6.2f, -22.6f, -2.8f)
                close()
                moveTo(248f, 512f)
                lineToRelative(154.3f, 0f)
                curveToRelative(16.4f, 0f, 29.7f, -13.3f, 29.7f, -29.7f)
                curveToRelative(0f, -72f, -42.7f, -134f, -104.1f, -162.1f)
                curveToRelative(-7.4f, -3.4f, -16.1f, -2.1f, -22.6f, 2.8f)
                lineToRelative(-57.4f, 43f)
                lineToRelative(0f, 146f)
                close()
            }
        }.build()
        return _UserGraduate!!
    }

@Suppress("ObjectPropertyName")
private var _UserGraduate: ImageVector? = null
