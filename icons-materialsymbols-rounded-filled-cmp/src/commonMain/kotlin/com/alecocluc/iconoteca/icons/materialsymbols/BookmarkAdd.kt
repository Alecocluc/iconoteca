package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BookmarkAdd: ImageVector
    get() {
        if (_BookmarkAdd != null) {
            return _BookmarkAdd!!
        }
        _BookmarkAdd = ImageVector.Builder(
            name = "BookmarkAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(700f, 265f)
                lineTo(640f, 265f)
                quadTo(627.25f, 265f, 618.63f, 256.32f)
                quadTo(610f, 247.65f, 610f, 234.82f)
                quadTo(610f, 222f, 618.63f, 213.5f)
                quadTo(627.25f, 205f, 640f, 205f)
                lineTo(700f, 205f)
                lineTo(700f, 145f)
                quadTo(700f, 132.25f, 708.68f, 123.62f)
                quadTo(717.35f, 115f, 730.18f, 115f)
                quadTo(743f, 115f, 751.5f, 123.62f)
                quadTo(760f, 132.25f, 760f, 145f)
                lineTo(760f, 205f)
                lineTo(820f, 205f)
                quadTo(832.75f, 205f, 841.38f, 213.68f)
                quadTo(850f, 222.35f, 850f, 235.18f)
                quadTo(850f, 248f, 841.38f, 256.5f)
                quadTo(832.75f, 265f, 820f, 265f)
                lineTo(760f, 265f)
                lineTo(760f, 325f)
                quadTo(760f, 337.75f, 751.32f, 346.37f)
                quadTo(742.65f, 355f, 729.82f, 355f)
                quadTo(717f, 355f, 708.5f, 346.37f)
                quadTo(700f, 337.75f, 700f, 325f)
                lineTo(700f, 265f)
                close()
                moveTo(480f, 720f)
                lineTo(284f, 804f)
                quadTo(254f, 817f, 227f, 799.24f)
                quadTo(200f, 781.49f, 200f, 749f)
                lineTo(200f, 175f)
                quadTo(200f, 150.25f, 217.63f, 132.62f)
                quadTo(235.25f, 115f, 260f, 115f)
                lineTo(552f, 115f)
                quadTo(565.5f, 115f, 572.25f, 127f)
                quadTo(579f, 139f, 571f, 151f)
                quadTo(560f, 170f, 555f, 191f)
                quadTo(550f, 212f, 550f, 235f)
                quadTo(550f, 302f, 593f, 352f)
                quadTo(636f, 402f, 700f, 413f)
                quadTo(709f, 414.33f, 716.13f, 414.67f)
                quadTo(723.25f, 415f, 730f, 415f)
                quadTo(742f, 415f, 751f, 422.95f)
                quadTo(760f, 430.89f, 760f, 443f)
                lineTo(760f, 749f)
                quadTo(760f, 781.49f, 733f, 799.24f)
                quadTo(706f, 817f, 676f, 804f)
                lineTo(480f, 720f)
                close()
            }
        }.build()
        return _BookmarkAdd!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkAdd: ImageVector? = null
