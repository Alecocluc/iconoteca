package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WifiProtectedSetup: ImageVector
    get() {
        if (_WifiProtectedSetup != null) {
            return _WifiProtectedSetup!!
        }
        _WifiProtectedSetup = ImageVector.Builder(
            name = "WifiProtectedSetup",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(627f, 750f)
                quadTo(644f, 717f, 653f, 680.5f)
                quadTo(662f, 644f, 662f, 605f)
                quadTo(662f, 525f, 627f, 458.5f)
                quadTo(592f, 392f, 532f, 348f)
                lineTo(440f, 440f)
                lineTo(440f, 120f)
                lineTo(760f, 120f)
                lineTo(668f, 212f)
                quadTo(720f, 259f, 751f, 324f)
                quadTo(782f, 389f, 782f, 465f)
                quadTo(782f, 556f, 739.5f, 630f)
                quadTo(697f, 704f, 627f, 750f)
                close()
                moveTo(200f, 840f)
                lineTo(292f, 748f)
                quadTo(239f, 701f, 208.5f, 636f)
                quadTo(178f, 571f, 178f, 495f)
                quadTo(178f, 404f, 220.5f, 330f)
                quadTo(263f, 256f, 334f, 210f)
                quadTo(317f, 243f, 307.5f, 279.5f)
                quadTo(298f, 316f, 298f, 355f)
                quadTo(298f, 435f, 333.5f, 501.5f)
                quadTo(369f, 568f, 428f, 612f)
                lineTo(520f, 520f)
                lineTo(520f, 840f)
                lineTo(200f, 840f)
                close()
            }
        }.build()
        return _WifiProtectedSetup!!
    }

@Suppress("ObjectPropertyName")
private var _WifiProtectedSetup: ImageVector? = null
