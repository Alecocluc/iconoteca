package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.WaterDrop: ImageVector
    get() {
        if (_WaterDrop != null) {
            return _WaterDrop!!
        }
        _WaterDrop = ImageVector.Builder(
            name = "WaterDrop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251.5f, 786f)
                quadTo(160f, 692f, 160f, 552f)
                quadTo(160f, 488f, 189f, 425f)
                quadTo(218f, 362f, 261.5f, 304f)
                quadTo(305f, 246f, 355.5f, 195.5f)
                quadTo(406f, 145f, 450f, 106f)
                quadTo(457f, 100f, 464.5f, 97.5f)
                quadTo(472f, 95f, 480f, 95f)
                quadTo(488f, 95f, 495.5f, 97.5f)
                quadTo(503f, 100f, 510f, 106f)
                quadTo(554f, 145f, 604.5f, 195.5f)
                quadTo(655f, 246f, 698.5f, 304f)
                quadTo(742f, 362f, 771f, 425f)
                quadTo(800f, 488f, 800f, 552f)
                quadTo(800f, 692f, 708.5f, 786f)
                quadTo(617f, 880f, 480f, 880f)
                quadTo(343f, 880f, 251.5f, 786f)
                close()
                moveTo(666f, 743.5f)
                quadTo(740f, 667f, 740f, 552f)
                quadTo(740f, 473f, 673.5f, 372.5f)
                quadTo(607f, 272f, 480f, 160f)
                quadTo(353f, 272f, 286.5f, 372.5f)
                quadTo(220f, 473f, 220f, 552f)
                quadTo(220f, 667f, 294f, 743.5f)
                quadTo(368f, 820f, 480f, 820f)
                quadTo(592f, 820f, 666f, 743.5f)
                close()
                moveTo(480f, 480f)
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
        return _WaterDrop!!
    }

@Suppress("ObjectPropertyName")
private var _WaterDrop: ImageVector? = null
