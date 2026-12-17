package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PlannerBannerAdPt: ImageVector
    get() {
        if (_PlannerBannerAdPt != null) {
            return _PlannerBannerAdPt!!
        }
        _PlannerBannerAdPt = ImageVector.Builder(
            name = "PlannerBannerAdPt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(448f, 688f)
                lineTo(390f, 615f)
                quadTo(385f, 609f, 378f, 609f)
                quadTo(371f, 609f, 366f, 615f)
                lineTo(302f, 699f)
                quadTo(296f, 707f, 300.5f, 715f)
                quadTo(305f, 723f, 314f, 723f)
                lineTo(651f, 723f)
                quadTo(660.21f, 723f, 664.1f, 715f)
                quadTo(668f, 707f, 663f, 699f)
                lineTo(565f, 568f)
                quadTo(560f, 562f, 553f, 562f)
                quadTo(546f, 562f, 541f, 568f)
                lineTo(448f, 688f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _PlannerBannerAdPt!!
    }

@Suppress("ObjectPropertyName")
private var _PlannerBannerAdPt: ImageVector? = null
