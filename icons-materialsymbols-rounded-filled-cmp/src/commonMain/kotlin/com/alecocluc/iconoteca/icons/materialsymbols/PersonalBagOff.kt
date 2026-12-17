package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PersonalBagOff: ImageVector
    get() {
        if (_PersonalBagOff != null) {
            return _PersonalBagOff!!
        }
        _PersonalBagOff = ImageVector.Builder(
            name = "PersonalBagOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 80f)
                quadTo(524f, 80f, 554.5f, 113f)
                quadTo(585f, 146f, 585f, 190f)
                lineTo(585f, 209f)
                quadTo(661f, 239f, 710.5f, 310.5f)
                quadTo(760f, 382f, 760f, 470f)
                lineTo(760f, 598f)
                quadTo(760f, 618f, 741.5f, 625.5f)
                quadTo(723f, 633f, 709f, 619f)
                lineTo(393f, 303f)
                quadTo(385f, 295f, 380f, 283.5f)
                quadTo(375f, 272f, 375f, 260f)
                lineTo(375f, 190f)
                quadTo(375f, 146f, 405.5f, 113f)
                quadTo(436f, 80f, 480f, 80f)
                close()
                moveTo(447.5f, 155f)
                quadTo(435f, 170f, 435f, 190f)
                lineTo(435f, 192f)
                quadTo(441f, 191f, 456.5f, 190.5f)
                quadTo(472f, 190f, 480f, 190f)
                quadTo(489f, 190f, 504.5f, 190.5f)
                quadTo(520f, 191f, 525f, 192f)
                lineTo(525f, 190f)
                quadTo(525f, 170f, 512.5f, 155f)
                quadTo(500f, 140f, 480f, 140f)
                quadTo(460f, 140f, 447.5f, 155f)
                close()
                moveTo(799f, 879f)
                lineTo(674f, 755f)
                lineTo(760f, 755f)
                lineTo(760f, 820f)
                quadTo(760f, 844f, 742f, 862f)
                quadTo(724f, 880f, 700f, 880f)
                lineTo(260f, 880f)
                quadTo(236f, 880f, 218f, 862f)
                quadTo(200f, 844f, 200f, 820f)
                lineTo(200f, 470f)
                quadTo(200f, 432f, 210.5f, 393.5f)
                quadTo(221f, 355f, 242f, 323f)
                lineTo(96f, 177f)
                quadTo(87f, 168f, 87f, 155.5f)
                quadTo(87f, 143f, 96f, 134f)
                quadTo(105f, 125f, 117.5f, 125f)
                quadTo(130f, 125f, 139f, 134f)
                lineTo(842f, 837f)
                quadTo(851f, 846f, 851f, 858f)
                quadTo(851f, 870f, 842f, 879f)
                quadTo(833f, 888f, 820.5f, 888f)
                quadTo(808f, 888f, 799f, 879f)
                close()
                moveTo(400f, 480f)
                lineTo(320f, 480f)
                quadTo(307f, 480f, 298.5f, 488.5f)
                quadTo(290f, 497f, 290f, 510f)
                quadTo(290f, 523f, 298.5f, 531.5f)
                quadTo(307f, 540f, 320f, 540f)
                lineTo(460f, 540f)
                lineTo(400f, 480f)
                close()
            }
        }.build()
        return _PersonalBagOff!!
    }

@Suppress("ObjectPropertyName")
private var _PersonalBagOff: ImageVector? = null
