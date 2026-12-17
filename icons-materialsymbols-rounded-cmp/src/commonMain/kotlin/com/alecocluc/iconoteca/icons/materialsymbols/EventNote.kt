package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.EventNote: ImageVector
    get() {
        if (_EventNote != null) {
            return _EventNote!!
        }
        _EventNote = ImageVector.Builder(
            name = "EventNote",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(310f, 540f)
                quadTo(297.25f, 540f, 288.63f, 531.32f)
                quadTo(280f, 522.65f, 280f, 509.82f)
                quadTo(280f, 497f, 288.63f, 488.5f)
                quadTo(297.25f, 480f, 310f, 480f)
                lineTo(650f, 480f)
                quadTo(662.75f, 480f, 671.38f, 488.68f)
                quadTo(680f, 497.35f, 680f, 510.18f)
                quadTo(680f, 523f, 671.38f, 531.5f)
                quadTo(662.75f, 540f, 650f, 540f)
                lineTo(310f, 540f)
                close()
                moveTo(310f, 720f)
                quadTo(297.25f, 720f, 288.63f, 711.32f)
                quadTo(280f, 702.65f, 280f, 689.82f)
                quadTo(280f, 677f, 288.63f, 668.5f)
                quadTo(297.25f, 660f, 310f, 660f)
                lineTo(529f, 660f)
                quadTo(541.75f, 660f, 550.38f, 668.68f)
                quadTo(559f, 677.35f, 559f, 690.18f)
                quadTo(559f, 703f, 550.38f, 711.5f)
                quadTo(541.75f, 720f, 529f, 720f)
                lineTo(310f, 720f)
                close()
            }
        }.build()
        return _EventNote!!
    }

@Suppress("ObjectPropertyName")
private var _EventNote: ImageVector? = null
