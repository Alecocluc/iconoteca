package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TengeSign: ImageVector
    get() {
        if (_TengeSign != null) {
            return _TengeSign!!
        }
        _TengeSign = ImageVector.Builder(
            name = "TengeSign",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 56f)
                curveTo(0f, 42.7f, 10.7f, 32f, 24f, 32f)
                lineToRelative(336f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(24f, 80f)
                curveTo(10.7f, 80f, 0f, 69.3f, 0f, 56f)
                close()
                moveTo(0f, 160f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(320f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -256f)
                lineToRelative(-128f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
            }
        }.build()
        return _TengeSign!!
    }

@Suppress("ObjectPropertyName")
private var _TengeSign: ImageVector? = null
