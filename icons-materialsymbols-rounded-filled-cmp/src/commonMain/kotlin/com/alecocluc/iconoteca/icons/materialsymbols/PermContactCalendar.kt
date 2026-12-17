package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PermContactCalendar: ImageVector
    get() {
        if (_PermContactCalendar != null) {
            return _PermContactCalendar!!
        }
        _PermContactCalendar = ImageVector.Builder(
            name = "PermContactCalendar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 780f)
                quadTo(238f, 723f, 315.5f, 691.5f)
                quadTo(393f, 660f, 480f, 660f)
                quadTo(567f, 660f, 644f, 691.5f)
                quadTo(721f, 723f, 780f, 780f)
                lineTo(780f, 200f)
                lineTo(180f, 200f)
                lineTo(180f, 780f)
                close()
                moveTo(383.5f, 526.5f)
                quadTo(344f, 487f, 344f, 430f)
                quadTo(344f, 373f, 383.5f, 333.5f)
                quadTo(423f, 294f, 480f, 294f)
                quadTo(537f, 294f, 576.5f, 333.5f)
                quadTo(616f, 373f, 616f, 430f)
                quadTo(616f, 487f, 576.5f, 526.5f)
                quadTo(537f, 566f, 480f, 566f)
                quadTo(423f, 566f, 383.5f, 526.5f)
                close()
                moveTo(180f, 880f)
                quadTo(156f, 880f, 138f, 862f)
                quadTo(120f, 844f, 120f, 820f)
                lineTo(120f, 200f)
                quadTo(120f, 176f, 138f, 158f)
                quadTo(156f, 140f, 180f, 140f)
                lineTo(245f, 140f)
                lineTo(245f, 112f)
                quadTo(245f, 98f, 254f, 89f)
                quadTo(263f, 80f, 277f, 80f)
                quadTo(291f, 80f, 300.5f, 89f)
                quadTo(310f, 98f, 310f, 112f)
                lineTo(310f, 140f)
                lineTo(650f, 140f)
                lineTo(650f, 112f)
                quadTo(650f, 98f, 659f, 89f)
                quadTo(668f, 80f, 682f, 80f)
                quadTo(696f, 80f, 705.5f, 89f)
                quadTo(715f, 98f, 715f, 112f)
                lineTo(715f, 140f)
                lineTo(780f, 140f)
                quadTo(804f, 140f, 822f, 158f)
                quadTo(840f, 176f, 840f, 200f)
                lineTo(840f, 820f)
                quadTo(840f, 844f, 822f, 862f)
                quadTo(804f, 880f, 780f, 880f)
                lineTo(180f, 880f)
                close()
            }
        }.build()
        return _PermContactCalendar!!
    }

@Suppress("ObjectPropertyName")
private var _PermContactCalendar: ImageVector? = null
