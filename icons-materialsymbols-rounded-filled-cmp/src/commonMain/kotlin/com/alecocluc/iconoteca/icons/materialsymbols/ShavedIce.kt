package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShavedIce: ImageVector
    get() {
        if (_ShavedIce != null) {
            return _ShavedIce!!
        }
        _ShavedIce = ImageVector.Builder(
            name = "ShavedIce",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(318f, 840f)
                quadTo(265f, 840f, 224.5f, 807f)
                quadTo(184f, 774f, 167f, 723f)
                lineTo(132f, 613f)
                quadTo(127f, 599f, 136.5f, 586.5f)
                quadTo(146f, 574f, 161f, 574f)
                lineTo(799f, 574f)
                quadTo(814f, 574f, 823.5f, 586.5f)
                quadTo(833f, 599f, 828f, 613f)
                lineTo(793f, 723f)
                quadTo(776f, 774f, 735.5f, 807f)
                quadTo(695f, 840f, 642f, 840f)
                lineTo(318f, 840f)
                close()
                moveTo(202f, 514f)
                quadTo(207f, 479f, 221f, 446.5f)
                quadTo(235f, 414f, 258f, 386f)
                quadTo(250f, 375f, 246f, 361f)
                quadTo(242f, 347f, 242f, 332f)
                quadTo(242f, 275f, 281.5f, 233f)
                quadTo(321f, 191f, 379f, 183f)
                quadTo(394f, 155f, 421f, 137.5f)
                quadTo(448f, 120f, 480f, 120f)
                quadTo(512f, 120f, 538.5f, 137.5f)
                quadTo(565f, 155f, 582f, 183f)
                quadTo(627f, 190f, 662f, 217.5f)
                quadTo(697f, 245f, 711f, 286f)
                lineTo(773f, 189f)
                quadTo(780f, 178f, 791.5f, 175.5f)
                quadTo(803f, 173f, 814f, 180f)
                quadTo(825f, 187f, 827.5f, 199f)
                quadTo(830f, 211f, 823f, 222f)
                lineTo(710f, 397f)
                quadTo(730f, 423f, 742f, 452.5f)
                quadTo(754f, 482f, 759f, 514f)
                lineTo(202f, 514f)
                close()
                moveTo(348f, 365f)
                lineTo(480f, 322f)
                lineTo(612f, 365f)
                quadTo(629f, 371f, 644f, 361f)
                quadTo(659f, 351f, 659f, 332f)
                quadTo(659f, 298f, 636f, 273f)
                quadTo(613f, 248f, 580f, 243f)
                lineTo(544f, 238f)
                lineTo(526f, 207f)
                quadTo(518f, 194f, 506f, 186.5f)
                quadTo(494f, 179f, 480f, 179f)
                quadTo(465f, 179f, 452.5f, 186.5f)
                quadTo(440f, 194f, 434f, 207f)
                lineTo(416f, 238f)
                lineTo(381f, 243f)
                quadTo(346f, 248f, 323.5f, 273f)
                quadTo(301f, 298f, 301f, 332f)
                quadTo(301f, 351f, 316f, 361f)
                quadTo(331f, 371f, 348f, 365f)
                close()
            }
        }.build()
        return _ShavedIce!!
    }

@Suppress("ObjectPropertyName")
private var _ShavedIce: ImageVector? = null
