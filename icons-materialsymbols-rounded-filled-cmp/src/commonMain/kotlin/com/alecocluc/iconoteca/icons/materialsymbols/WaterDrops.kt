package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.WaterDrops: ImageVector
    get() {
        if (_WaterDrops != null) {
            return _WaterDrops!!
        }
        _WaterDrops = ImageVector.Builder(
            name = "WaterDrops",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(343f, 880f, 251.5f, 786f)
                quadTo(160f, 692f, 160f, 552f)
                quadTo(160f, 456f, 232.5f, 344.5f)
                quadTo(305f, 233f, 452f, 104f)
                quadTo(464f, 93f, 480f, 93f)
                quadTo(496f, 93f, 507f, 103f)
                quadTo(533f, 126f, 556.5f, 147.5f)
                quadTo(580f, 169f, 601f, 191f)
                quadTo(569f, 228f, 539.5f, 274.5f)
                quadTo(510f, 321f, 510f, 372f)
                quadTo(510f, 454f, 565.5f, 512f)
                quadTo(621f, 570f, 700f, 570f)
                quadTo(711f, 570f, 755.5f, 560.5f)
                quadTo(800f, 551f, 800f, 552f)
                quadTo(800f, 692f, 708.5f, 786f)
                quadTo(617f, 880f, 480f, 880f)
                close()
                moveTo(607.5f, 469.5f)
                quadTo(570f, 429f, 570f, 372f)
                quadTo(570f, 336f, 596.5f, 293.5f)
                quadTo(623f, 251f, 683f, 190f)
                quadTo(690f, 183f, 700f, 183f)
                quadTo(710f, 183f, 717f, 190f)
                quadTo(780f, 253f, 805f, 293.5f)
                quadTo(830f, 334f, 830f, 372f)
                quadTo(830f, 429f, 792.5f, 469.5f)
                quadTo(755f, 510f, 700f, 510f)
                quadTo(645f, 510f, 607.5f, 469.5f)
                close()
                moveTo(479f, 752f)
                quadTo(495f, 752f, 503.5f, 746.5f)
                quadTo(512f, 741f, 512f, 730f)
                quadTo(512f, 719f, 503.5f, 713f)
                quadTo(495f, 707f, 478f, 707f)
                quadTo(436f, 707f, 392.5f, 680.5f)
                quadTo(349f, 654f, 337f, 587f)
                quadTo(335f, 578f, 328f, 572.5f)
                quadTo(321f, 567f, 313f, 567f)
                quadTo(302f, 567f, 296f, 575.5f)
                quadTo(290f, 584f, 292f, 593f)
                quadTo(307f, 677f, 363f, 714.5f)
                quadTo(419f, 752f, 479f, 752f)
                close()
            }
        }.build()
        return _WaterDrops!!
    }

@Suppress("ObjectPropertyName")
private var _WaterDrops: ImageVector? = null
