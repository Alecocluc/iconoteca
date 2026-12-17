package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TabCloseRight: ImageVector
    get() {
        if (_TabCloseRight != null) {
            return _TabCloseRight!!
        }
        _TabCloseRight = ImageVector.Builder(
            name = "TabCloseRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(805f, 804f)
                lineTo(654f, 804f)
                quadTo(641f, 804f, 632.5f, 795.5f)
                quadTo(624f, 787f, 624f, 774f)
                quadTo(624f, 761f, 632.5f, 752.5f)
                quadTo(641f, 744f, 654f, 744f)
                lineTo(805f, 744f)
                lineTo(753f, 691f)
                quadTo(745f, 682f, 744.5f, 670f)
                quadTo(744f, 658f, 753f, 649f)
                quadTo(762f, 640f, 774f, 640f)
                quadTo(786f, 640f, 795f, 649f)
                lineTo(899f, 753f)
                quadTo(908f, 762f, 908f, 774f)
                quadTo(908f, 786f, 899f, 795f)
                lineTo(795f, 899f)
                quadTo(786f, 908f, 774f, 908f)
                quadTo(762f, 908f, 753f, 899f)
                quadTo(744f, 890f, 744.5f, 878f)
                quadTo(745f, 866f, 753f, 857f)
                lineTo(805f, 804f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 553f)
                quadTo(840f, 563f, 832.5f, 568f)
                quadTo(825f, 573f, 815f, 571f)
                quadTo(772f, 562f, 729.5f, 571f)
                quadTo(687f, 580f, 651f, 609f)
                lineTo(522f, 480f)
                lineTo(615f, 387f)
                quadTo(624f, 378f, 624f, 366f)
                quadTo(624f, 354f, 615f, 345f)
                quadTo(606f, 336f, 594f, 336f)
                quadTo(582f, 336f, 573f, 345f)
                lineTo(480f, 438f)
                lineTo(387f, 345f)
                quadTo(378f, 336f, 366f, 336f)
                quadTo(354f, 336f, 345f, 345f)
                quadTo(336f, 354f, 336f, 366f)
                quadTo(336f, 378f, 345f, 387f)
                lineTo(438f, 480f)
                lineTo(345f, 573f)
                quadTo(336f, 582f, 336f, 594f)
                quadTo(336f, 606f, 345f, 615f)
                quadTo(354f, 624f, 366f, 624f)
                quadTo(378f, 624f, 387f, 615f)
                lineTo(480f, 522f)
                lineTo(609f, 651f)
                quadTo(587f, 695f, 575.5f, 732.5f)
                quadTo(564f, 770f, 572f, 815f)
                quadTo(574f, 825f, 568.5f, 832.5f)
                quadTo(563f, 840f, 553f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _TabCloseRight!!
    }

@Suppress("ObjectPropertyName")
private var _TabCloseRight: ImageVector? = null
