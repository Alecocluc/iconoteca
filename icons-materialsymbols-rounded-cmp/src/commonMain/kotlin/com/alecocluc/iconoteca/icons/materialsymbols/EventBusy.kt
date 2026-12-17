package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.EventBusy: ImageVector
    get() {
        if (_EventBusy != null) {
            return _EventBusy!!
        }
        _EventBusy = ImageVector.Builder(
            name = "EventBusy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 642f)
                lineTo(402f, 721f)
                quadTo(393f, 730f, 381f, 730f)
                quadTo(369f, 730f, 360f, 721f)
                quadTo(351f, 712f, 351f, 699.5f)
                quadTo(351f, 687f, 360f, 678f)
                lineTo(438f, 600f)
                lineTo(359f, 522f)
                quadTo(350f, 513f, 350f, 501f)
                quadTo(350f, 489f, 359f, 480f)
                quadTo(368f, 471f, 380.5f, 471f)
                quadTo(393f, 471f, 402f, 480f)
                lineTo(480f, 558f)
                lineTo(558f, 479f)
                quadTo(567f, 470f, 579f, 470f)
                quadTo(591f, 470f, 600f, 479f)
                quadTo(609f, 488f, 609f, 500.5f)
                quadTo(609f, 513f, 600f, 522f)
                lineTo(522f, 600f)
                lineTo(601f, 678f)
                quadTo(610f, 687f, 610f, 699f)
                quadTo(610f, 711f, 601f, 720f)
                quadTo(592f, 729f, 579.5f, 729f)
                quadTo(567f, 729f, 558f, 720f)
                lineTo(480f, 642f)
                close()
                moveTo(180f, 880f)
                quadTo(156f, 880f, 138f, 862f)
                quadTo(120f, 844f, 120f, 820f)
                lineTo(120f, 200f)
                quadTo(120f, 176f, 138f, 158f)
                quadTo(156f, 140f, 180f, 140f)
                lineTo(245f, 140f)
                lineTo(245f, 112f)
                quadTo(245f, 98.4f, 254f, 89.2f)
                quadTo(263f, 80f, 277.02f, 80f)
                quadTo(291.04f, 80f, 300.52f, 89.2f)
                quadTo(310f, 98.4f, 310f, 112f)
                lineTo(310f, 140f)
                lineTo(650f, 140f)
                lineTo(650f, 112f)
                quadTo(650f, 98.4f, 659f, 89.2f)
                quadTo(668f, 80f, 682.02f, 80f)
                quadTo(696.04f, 80f, 705.52f, 89.2f)
                quadTo(715f, 98.4f, 715f, 112f)
                lineTo(715f, 140f)
                lineTo(780f, 140f)
                quadTo(804f, 140f, 822f, 158f)
                quadTo(840f, 176f, 840f, 200f)
                lineTo(840f, 820f)
                quadTo(840f, 844f, 822f, 862f)
                quadTo(804f, 880f, 780f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 390f)
                lineTo(180f, 390f)
                lineTo(180f, 820f)
                close()
                moveTo(180f, 330f)
                lineTo(780f, 330f)
                lineTo(780f, 200f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
                moveTo(180f, 330f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
            }
        }.build()
        return _EventBusy!!
    }

@Suppress("ObjectPropertyName")
private var _EventBusy: ImageVector? = null
