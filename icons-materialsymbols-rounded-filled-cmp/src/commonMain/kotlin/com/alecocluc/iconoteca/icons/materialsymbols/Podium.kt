package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Podium: ImageVector
    get() {
        if (_Podium != null) {
            return _Podium!!
        }
        _Podium = ImageVector.Builder(
            name = "Podium",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(469.5f, 219.5f)
                quadTo(449f, 240f, 420f, 240f)
                quadTo(407f, 240f, 395.5f, 235.5f)
                quadTo(384f, 231f, 374f, 223f)
                quadTo(347f, 239f, 329f, 264f)
                quadTo(311f, 289f, 310f, 320f)
                lineTo(805f, 320f)
                quadTo(819f, 320f, 828f, 330f)
                quadTo(837f, 340f, 835f, 354f)
                lineTo(804f, 574f)
                quadTo(802f, 585f, 793.5f, 592.5f)
                quadTo(785f, 600f, 774f, 600f)
                lineTo(694f, 600f)
                lineTo(702f, 540f)
                quadTo(706f, 477f, 679.5f, 443.5f)
                quadTo(653f, 410f, 613f, 410f)
                lineTo(347f, 410f)
                quadTo(307f, 410f, 280.5f, 443.5f)
                quadTo(254f, 477f, 258f, 540f)
                lineTo(266f, 600f)
                lineTo(186f, 600f)
                quadTo(175f, 600f, 166.5f, 592.5f)
                quadTo(158f, 585f, 156f, 574f)
                lineTo(125f, 354f)
                quadTo(123f, 340f, 132f, 330f)
                quadTo(141f, 320f, 155f, 320f)
                lineTo(250f, 320f)
                quadTo(251f, 271f, 278.5f, 231f)
                quadTo(306f, 191f, 350f, 168f)
                quadTo(351f, 139f, 371f, 119.5f)
                quadTo(391f, 100f, 420f, 100f)
                quadTo(449f, 100f, 469.5f, 120.5f)
                quadTo(490f, 141f, 490f, 170f)
                quadTo(490f, 199f, 469.5f, 219.5f)
                close()
                moveTo(374f, 810f)
                lineTo(586f, 810f)
                quadTo(597f, 810f, 605.5f, 802f)
                quadTo(614f, 794f, 615f, 783f)
                lineTo(643f, 503f)
                quadTo(645f, 490f, 635.5f, 480f)
                quadTo(626f, 470f, 613f, 470f)
                lineTo(347f, 470f)
                quadTo(333f, 470f, 324.5f, 479.5f)
                quadTo(316f, 489f, 317f, 503f)
                lineTo(345f, 783f)
                quadTo(346f, 794f, 354.5f, 802f)
                quadTo(363f, 810f, 374f, 810f)
                close()
            }
        }.build()
        return _Podium!!
    }

@Suppress("ObjectPropertyName")
private var _Podium: ImageVector? = null
