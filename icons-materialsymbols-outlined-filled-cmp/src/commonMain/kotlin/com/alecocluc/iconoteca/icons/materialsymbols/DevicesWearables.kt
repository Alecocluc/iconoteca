package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DevicesWearables: ImageVector
    get() {
        if (_DevicesWearables != null) {
            return _DevicesWearables!!
        }
        _DevicesWearables = ImageVector.Builder(
            name = "DevicesWearables",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 920f)
                quadTo(235f, 920f, 217.5f, 902.5f)
                quadTo(200f, 885f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(723f, 40f, 740.5f, 57.5f)
                quadTo(758f, 75f, 758f, 100f)
                lineTo(758f, 400f)
                lineTo(589f, 400f)
                lineTo(567f, 510f)
                quadTo(526f, 542f, 503f, 589.5f)
                quadTo(480f, 637f, 480f, 690f)
                quadTo(480f, 741f, 502.5f, 790f)
                quadTo(525f, 839f, 567f, 870f)
                lineTo(577f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(638f, 920f)
                lineTo(621f, 835f)
                quadTo(583f, 812f, 561.5f, 773.5f)
                quadTo(540f, 735f, 540f, 690f)
                quadTo(540f, 645f, 561.5f, 606.5f)
                quadTo(583f, 568f, 621f, 545f)
                lineTo(638f, 460f)
                lineTo(782f, 460f)
                lineTo(799f, 545f)
                quadTo(837f, 568f, 858.5f, 606.5f)
                quadTo(880f, 645f, 880f, 690f)
                quadTo(880f, 735f, 858.5f, 773.5f)
                quadTo(837f, 812f, 799f, 835f)
                lineTo(782f, 920f)
                lineTo(638f, 920f)
                close()
                moveTo(788f, 768f)
                quadTo(820f, 736f, 820f, 690f)
                quadTo(820f, 644f, 788f, 612f)
                quadTo(756f, 580f, 710f, 580f)
                quadTo(664f, 580f, 632f, 612f)
                quadTo(600f, 644f, 600f, 690f)
                quadTo(600f, 736f, 632f, 768f)
                quadTo(664f, 800f, 710f, 800f)
                quadTo(756f, 800f, 788f, 768f)
                close()
                moveTo(500f, 231f)
                quadTo(509f, 222f, 509f, 210f)
                quadTo(509f, 198f, 500f, 189f)
                quadTo(491f, 180f, 479f, 180f)
                quadTo(467f, 180f, 458f, 189f)
                quadTo(449f, 198f, 449f, 210f)
                quadTo(449f, 222f, 458f, 231f)
                quadTo(467f, 240f, 479f, 240f)
                quadTo(491f, 240f, 500f, 231f)
                close()
            }
        }.build()
        return _DevicesWearables!!
    }

@Suppress("ObjectPropertyName")
private var _DevicesWearables: ImageVector? = null
