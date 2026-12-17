package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LeftClick: ImageVector
    get() {
        if (_LeftClick != null) {
            return _LeftClick!!
        }
        _LeftClick = ImageVector.Builder(
            name = "LeftClick",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(782f, 860f)
                lineTo(650f, 729f)
                lineTo(615f, 835f)
                quadTo(611f, 846f, 600f, 845.5f)
                quadTo(589f, 845f, 586f, 834f)
                lineTo(488f, 507f)
                quadTo(486f, 499f, 492.5f, 492.5f)
                quadTo(499f, 486f, 507f, 488f)
                lineTo(834f, 586f)
                quadTo(845f, 589f, 845.5f, 600f)
                quadTo(846f, 611f, 835f, 615f)
                lineTo(729f, 650f)
                lineTo(861f, 782f)
                quadTo(878f, 799f, 878f, 821f)
                quadTo(878f, 843f, 861f, 860f)
                quadTo(844f, 877f, 821.5f, 877f)
                quadTo(799f, 877f, 782f, 860f)
                close()
                moveTo(240f, 480f)
                quadTo(240f, 380f, 310f, 310f)
                quadTo(380f, 240f, 480f, 240f)
                quadTo(561f, 240f, 622.5f, 286.5f)
                quadTo(684f, 333f, 708f, 406f)
                quadTo(712f, 418f, 706.5f, 429f)
                quadTo(701f, 440f, 689f, 444f)
                quadTo(677f, 448f, 666f, 442f)
                quadTo(655f, 436f, 651f, 424f)
                quadTo(634f, 370f, 587.5f, 335f)
                quadTo(541f, 300f, 480f, 300f)
                quadTo(405f, 300f, 352.5f, 352.5f)
                quadTo(300f, 405f, 300f, 480f)
                quadTo(300f, 540f, 335f, 587f)
                quadTo(370f, 634f, 424f, 651f)
                quadTo(436f, 655f, 442f, 666f)
                quadTo(448f, 677f, 444f, 689f)
                quadTo(440f, 701f, 429f, 707f)
                quadTo(418f, 713f, 406f, 709f)
                quadTo(332f, 685f, 286f, 622f)
                quadTo(240f, 559f, 240f, 480f)
                close()
            }
        }.build()
        return _LeftClick!!
    }

@Suppress("ObjectPropertyName")
private var _LeftClick: ImageVector? = null
