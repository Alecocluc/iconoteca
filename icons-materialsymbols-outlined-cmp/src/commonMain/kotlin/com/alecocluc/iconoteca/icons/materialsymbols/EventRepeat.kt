package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EventRepeat: ImageVector
    get() {
        if (_EventRepeat != null) {
            return _EventRepeat!!
        }
        _EventRepeat = ImageVector.Builder(
            name = "EventRepeat",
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
                lineTo(245f, 80f)
                lineTo(310f, 80f)
                lineTo(310f, 140f)
                lineTo(650f, 140f)
                lineTo(650f, 80f)
                lineTo(715f, 80f)
                lineTo(715f, 140f)
                lineTo(780f, 140f)
                quadTo(804f, 140f, 822f, 158f)
                quadTo(840f, 176f, 840f, 200f)
                lineTo(840f, 500f)
                lineTo(780f, 500f)
                lineTo(780f, 390f)
                lineTo(180f, 390f)
                lineTo(180f, 820f)
                lineTo(504f, 820f)
                lineTo(504f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(760f, 960f)
                quadTo(687f, 960f, 632.5f, 914.5f)
                quadTo(578f, 869f, 564f, 800f)
                lineTo(626f, 800f)
                quadTo(639f, 844f, 675.5f, 872f)
                quadTo(712f, 900f, 760f, 900f)
                quadTo(818f, 900f, 859f, 859f)
                quadTo(900f, 818f, 900f, 760f)
                quadTo(900f, 702f, 859f, 661f)
                quadTo(818f, 620f, 760f, 620f)
                quadTo(731f, 620f, 706f, 630.5f)
                quadTo(681f, 641f, 662f, 660f)
                lineTo(720f, 660f)
                lineTo(720f, 720f)
                lineTo(560f, 720f)
                lineTo(560f, 560f)
                lineTo(620f, 560f)
                lineTo(620f, 617f)
                quadTo(647f, 591f, 683f, 575.5f)
                quadTo(719f, 560f, 760f, 560f)
                quadTo(843f, 560f, 901.5f, 618.5f)
                quadTo(960f, 677f, 960f, 760f)
                quadTo(960f, 843f, 901.5f, 901.5f)
                quadTo(843f, 960f, 760f, 960f)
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
        return _EventRepeat!!
    }

@Suppress("ObjectPropertyName")
private var _EventRepeat: ImageVector? = null
