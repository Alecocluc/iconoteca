package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.NearbyError: ImageVector
    get() {
        if (_NearbyError != null) {
            return _NearbyError!!
        }
        _NearbyError = ImageVector.Builder(
            name = "NearbyError",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(815f, 747f)
                lineTo(815f, 404f)
                lineTo(875f, 404f)
                lineTo(875f, 747f)
                lineTo(815f, 747f)
                close()
                moveTo(845f, 887f)
                quadTo(831f, 887f, 820.5f, 876.5f)
                quadTo(810f, 866f, 810f, 852f)
                quadTo(810f, 838f, 820.5f, 827.5f)
                quadTo(831f, 817f, 845f, 817f)
                quadTo(859f, 817f, 869.5f, 827.5f)
                quadTo(880f, 838f, 880f, 852f)
                quadTo(880f, 866f, 869.5f, 876.5f)
                quadTo(859f, 887f, 845f, 887f)
                close()
                moveTo(481f, 901f)
                lineTo(59f, 479f)
                lineTo(481f, 57f)
                lineTo(755f, 332f)
                lineTo(755f, 442f)
                lineTo(480f, 167f)
                lineTo(167f, 480f)
                lineTo(480f, 793f)
                lineTo(755f, 518f)
                lineTo(755f, 627f)
                lineTo(481f, 901f)
                close()
                moveTo(480f, 703f)
                lineTo(257f, 480f)
                lineTo(480f, 257f)
                lineTo(703f, 480f)
                lineTo(480f, 703f)
                close()
            }
        }.build()
        return _NearbyError!!
    }

@Suppress("ObjectPropertyName")
private var _NearbyError: ImageVector? = null
