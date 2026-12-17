package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.EventAvailable: ImageVector
    get() {
        if (_EventAvailable != null) {
            return _EventAvailable!!
        }
        _EventAvailable = ImageVector.Builder(
            name = "EventAvailable",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(433f, 647f)
                lineTo(596f, 484f)
                quadTo(605f, 475f, 617f, 475.5f)
                quadTo(629f, 476f, 638f, 485f)
                quadTo(647f, 494f, 647f, 506.2f)
                quadTo(647f, 518.39f, 638f, 527f)
                lineTo(454f, 711f)
                quadTo(445f, 720f, 433f, 720f)
                quadTo(421f, 720f, 412f, 711f)
                lineTo(316f, 616f)
                quadTo(307f, 607.39f, 307f, 595.2f)
                quadTo(307f, 583f, 316f, 574f)
                quadTo(325f, 565f, 337f, 565.5f)
                quadTo(349f, 566f, 358f, 574f)
                lineTo(433f, 647f)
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
        return _EventAvailable!!
    }

@Suppress("ObjectPropertyName")
private var _EventAvailable: ImageVector? = null
