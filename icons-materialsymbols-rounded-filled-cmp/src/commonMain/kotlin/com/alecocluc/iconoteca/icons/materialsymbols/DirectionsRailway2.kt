package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DirectionsRailway2: ImageVector
    get() {
        if (_DirectionsRailway2 != null) {
            return _DirectionsRailway2!!
        }
        _DirectionsRailway2 = ImageVector.Builder(
            name = "DirectionsRailway2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(197f, 880f)
                quadTo(187f, 880f, 183f, 870.5f)
                quadTo(179f, 861f, 186f, 854f)
                lineTo(240f, 800f)
                lineTo(720f, 800f)
                lineTo(774f, 854f)
                quadTo(781f, 861f, 777.5f, 870.5f)
                quadTo(774f, 880f, 764f, 880f)
                lineTo(197f, 880f)
                close()
                moveTo(279f, 760f)
                lineTo(322f, 716f)
                lineTo(293f, 716f)
                quadTo(238f, 716f, 199f, 677.5f)
                quadTo(160f, 639f, 160f, 584f)
                lineTo(160f, 317f)
                quadTo(160f, 189f, 253f, 115f)
                quadTo(346f, 41f, 480f, 41f)
                quadTo(614f, 41f, 707f, 115f)
                quadTo(800f, 189f, 800f, 317f)
                lineTo(800f, 584f)
                quadTo(800f, 639f, 761f, 677.5f)
                quadTo(722f, 716f, 667f, 716f)
                lineTo(637f, 716f)
                lineTo(681f, 760f)
                lineTo(279f, 760f)
                close()
                moveTo(523.5f, 578.5f)
                quadTo(541f, 561f, 541f, 536f)
                quadTo(541f, 511f, 523.5f, 493.5f)
                quadTo(506f, 476f, 481f, 476f)
                quadTo(456f, 476f, 438.5f, 493.5f)
                quadTo(421f, 511f, 421f, 536f)
                quadTo(421f, 561f, 438.5f, 578.5f)
                quadTo(456f, 596f, 481f, 596f)
                quadTo(506f, 596f, 523.5f, 578.5f)
                close()
                moveTo(220f, 356f)
                lineTo(740f, 356f)
                lineTo(740f, 317f)
                quadTo(740f, 290f, 734f, 266f)
                quadTo(728f, 242f, 717f, 221f)
                lineTo(243f, 221f)
                quadTo(232f, 242f, 226f, 266f)
                quadTo(220f, 290f, 220f, 317f)
                lineTo(220f, 356f)
                close()
            }
        }.build()
        return _DirectionsRailway2!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsRailway2: ImageVector? = null
