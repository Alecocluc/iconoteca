package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PaperPlane: ImageVector
    get() {
        if (_PaperPlane != null) {
            return _PaperPlane!!
        }
        _PaperPlane = ImageVector.Builder(
            name = "PaperPlane",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(536.4f, -26.3f)
                curveToRelative(9.8f, -3.5f, 20.6f, -1f, 28f, 6.3f)
                reflectiveCurveToRelative(9.8f, 18.2f, 6.3f, 28f)
                lineToRelative(-178f, 496.9f)
                curveToRelative(-5f, 13.9f, -18.1f, 23.1f, -32.8f, 23.1f)
                curveToRelative(-14.2f, 0f, -27f, -8.6f, -32.3f, -21.7f)
                lineToRelative(-64.2f, -158f)
                curveToRelative(-4.5f, -11f, -2.5f, -23.6f, 5.2f, -32.6f)
                lineToRelative(94.5f, -112.4f)
                curveToRelative(5.1f, -6.1f, 4.7f, -15f, -0.9f, -20.6f)
                reflectiveCurveToRelative(-14.6f, -6f, -20.6f, -0.9f)
                lineTo(229.2f, 276.1f)
                curveToRelative(-9.1f, 7.6f, -21.6f, 9.6f, -32.6f, 5.2f)
                lineTo(38.1f, 216.8f)
                curveToRelative(-13.1f, -5.3f, -21.7f, -18.1f, -21.7f, -32.3f)
                curveToRelative(0f, -14.7f, 9.2f, -27.8f, 23.1f, -32.8f)
                lineToRelative(496.9f, -178f)
                close()
            }
        }.build()
        return _PaperPlane!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlane: ImageVector? = null
