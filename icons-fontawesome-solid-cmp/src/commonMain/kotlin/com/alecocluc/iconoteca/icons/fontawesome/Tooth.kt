package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Tooth: ImageVector
    get() {
        if (_Tooth != null) {
            return _Tooth!!
        }
        _Tooth = ImageVector.Builder(
            name = "Tooth",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(145f, 5.7f)
                lineTo(224f, 32f)
                lineTo(303f, 5.7f)
                curveTo(314.3f, 1.9f, 326f, 0f, 337.9f, 0f)
                curveTo(398.7f, 0f, 448f, 49.3f, 448f, 110.1f)
                lineToRelative(0f, 68.5f)
                curveToRelative(0f, 29.4f, -9.5f, 58.1f, -27.2f, 81.6f)
                lineToRelative(-1.1f, 1.5f)
                curveToRelative(-12.9f, 17.2f, -21.3f, 37.4f, -24.3f, 58.7f)
                lineTo(373.7f, 471.9f)
                curveToRelative(-3.3f, 23f, -23f, 40.1f, -46.2f, 40.1f)
                curveToRelative(-22.8f, 0f, -42.3f, -16.5f, -46f, -39f)
                lineTo(261.3f, 351.6f)
                curveToRelative(-3f, -18.2f, -18.8f, -31.6f, -37.3f, -31.6f)
                reflectiveCurveToRelative(-34.2f, 13.4f, -37.3f, 31.6f)
                lineTo(166.5f, 473f)
                curveToRelative(-3.8f, 22.5f, -23.2f, 39f, -46f, 39f)
                curveToRelative(-23.2f, 0f, -42.9f, -17.1f, -46.2f, -40.1f)
                lineTo(52.6f, 320.5f)
                curveToRelative(-3f, -21.3f, -11.4f, -41.5f, -24.3f, -58.7f)
                lineToRelative(-1.1f, -1.5f)
                curveTo(9.5f, 236.7f, 0f, 208.1f, 0f, 178.7f)
                lineToRelative(0f, -68.5f)
                curveTo(0f, 49.3f, 49.3f, 0f, 110.1f, 0f)
                curveTo(122f, 0f, 133.7f, 1.9f, 145f, 5.7f)
                close()
            }
        }.build()
        return _Tooth!!
    }

@Suppress("ObjectPropertyName")
private var _Tooth: ImageVector? = null
