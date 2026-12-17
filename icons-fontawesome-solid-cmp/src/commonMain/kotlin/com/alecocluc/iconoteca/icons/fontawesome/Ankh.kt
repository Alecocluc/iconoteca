package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Ankh: ImageVector
    get() {
        if (_Ankh != null) {
            return _Ankh!!
        }
        _Ankh = ImageVector.Builder(
            name = "Ankh",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 128f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                reflectiveCurveToRelative(64f, 28.7f, 64f, 64f)
                curveToRelative(0f, 41.6f, -20.7f, 76.6f, -46.6f, 104.1f)
                curveToRelative(-5.9f, 6.2f, -11.8f, 11.8f, -17.4f, 16.7f)
                curveToRelative(-5.6f, -4.9f, -11.5f, -10.5f, -17.4f, -16.7f)
                curveToRelative(-25.9f, -27.5f, -46.6f, -62.6f, -46.6f, -104.1f)
                close()
                moveTo(160f, 0f)
                curveTo(89.3f, 0f, 32f, 57.3f, 32f, 128f)
                curveTo(32f, 180.4f, 53.5f, 223.5f, 78.8f, 256f)
                lineTo(32f, 256f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -160f)
                lineToRelative(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-46.8f, 0f)
                curveTo(266.5f, 223.5f, 288f, 180.4f, 288f, 128f)
                curveTo(288f, 57.3f, 230.7f, 0f, 160f, 0f)
                close()
            }
        }.build()
        return _Ankh!!
    }

@Suppress("ObjectPropertyName")
private var _Ankh: ImageVector? = null
