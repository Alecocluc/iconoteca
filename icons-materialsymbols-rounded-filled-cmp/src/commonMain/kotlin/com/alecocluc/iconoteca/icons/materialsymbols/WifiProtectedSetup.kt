package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.WifiProtectedSetup: ImageVector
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
                moveTo(670f, 713f)
                quadTo(648f, 732f, 649f, 710f)
                quadTo(650f, 688f, 653f, 680f)
                quadTo(658f, 662f, 660f, 643.5f)
                quadTo(662f, 625f, 662f, 605f)
                quadTo(662f, 525f, 627f, 458.5f)
                quadTo(592f, 392f, 532f, 348f)
                lineTo(466f, 414f)
                quadTo(459f, 421f, 449.5f, 417.5f)
                quadTo(440f, 414f, 440f, 404f)
                lineTo(440f, 150f)
                quadTo(440f, 137f, 448.5f, 128.5f)
                quadTo(457f, 120f, 470f, 120f)
                lineTo(724f, 120f)
                quadTo(734f, 120f, 737.5f, 129.5f)
                quadTo(741f, 139f, 734f, 146f)
                lineTo(668f, 212f)
                quadTo(720f, 259f, 751f, 324f)
                quadTo(782f, 389f, 782f, 465f)
                quadTo(782f, 510f, 770.5f, 551.5f)
                quadTo(759f, 593f, 739f, 630f)
                quadTo(725f, 655f, 708.5f, 675f)
                quadTo(692f, 695f, 670f, 713f)
                close()
                moveTo(226f, 814f)
                lineTo(292f, 748f)
                quadTo(239f, 701f, 208.5f, 636f)
                quadTo(178f, 571f, 178f, 495f)
                quadTo(178f, 450f, 189.5f, 408.5f)
                quadTo(201f, 367f, 221f, 330f)
                quadTo(235f, 305f, 251.5f, 285f)
                quadTo(268f, 265f, 290f, 247f)
                quadTo(312f, 229f, 311.5f, 250f)
                quadTo(311f, 271f, 308f, 279f)
                quadTo(303f, 297f, 300.5f, 316f)
                quadTo(298f, 335f, 298f, 355f)
                quadTo(298f, 435f, 333.5f, 501.5f)
                quadTo(369f, 568f, 428f, 612f)
                lineTo(494f, 546f)
                quadTo(501f, 539f, 510.5f, 542.5f)
                quadTo(520f, 546f, 520f, 556f)
                lineTo(520f, 810f)
                quadTo(520f, 823f, 511.5f, 831.5f)
                quadTo(503f, 840f, 490f, 840f)
                lineTo(236f, 840f)
                quadTo(226f, 840f, 222.5f, 830.5f)
                quadTo(219f, 821f, 226f, 814f)
                close()
            }
        }.build()
        return _WifiProtectedSetup!!
    }

@Suppress("ObjectPropertyName")
private var _WifiProtectedSetup: ImageVector? = null
