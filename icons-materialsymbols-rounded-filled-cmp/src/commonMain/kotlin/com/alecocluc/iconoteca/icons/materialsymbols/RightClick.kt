package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.RightClick: ImageVector
    get() {
        if (_RightClick != null) {
            return _RightClick!!
        }
        _RightClick = ImageVector.Builder(
            name = "RightClick",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(179f, 860f)
                quadTo(162f, 877f, 139.5f, 877f)
                quadTo(117f, 877f, 100f, 860f)
                quadTo(83f, 843f, 83f, 821f)
                quadTo(83f, 799f, 100f, 782f)
                lineTo(232f, 650f)
                lineTo(126f, 615f)
                quadTo(115f, 611f, 115.5f, 600f)
                quadTo(116f, 589f, 127f, 586f)
                lineTo(454f, 488f)
                quadTo(462f, 486f, 468.5f, 492.5f)
                quadTo(475f, 499f, 473f, 507f)
                lineTo(375f, 834f)
                quadTo(372f, 845f, 361f, 845.5f)
                quadTo(350f, 846f, 346f, 835f)
                lineTo(311f, 729f)
                lineTo(179f, 860f)
                close()
                moveTo(721f, 480f)
                quadTo(721f, 559f, 675f, 622f)
                quadTo(629f, 685f, 555f, 709f)
                quadTo(543f, 713f, 532f, 707f)
                quadTo(521f, 701f, 517f, 689f)
                quadTo(513f, 677f, 519f, 666f)
                quadTo(525f, 655f, 537f, 651f)
                quadTo(591f, 634f, 626f, 587f)
                quadTo(661f, 540f, 661f, 480f)
                quadTo(661f, 405f, 608.5f, 352.5f)
                quadTo(556f, 300f, 481f, 300f)
                quadTo(420f, 300f, 373.5f, 335f)
                quadTo(327f, 370f, 310f, 424f)
                quadTo(306f, 436f, 295f, 442f)
                quadTo(284f, 448f, 272f, 444f)
                quadTo(260f, 440f, 254.5f, 429f)
                quadTo(249f, 418f, 253f, 406f)
                quadTo(277f, 333f, 338.5f, 286.5f)
                quadTo(400f, 240f, 481f, 240f)
                quadTo(581f, 240f, 651f, 310f)
                quadTo(721f, 380f, 721f, 480f)
                close()
            }
        }.build()
        return _RightClick!!
    }

@Suppress("ObjectPropertyName")
private var _RightClick: ImageVector? = null
