package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PanoramaVertical: ImageVector
    get() {
        if (_PanoramaVertical != null) {
            return _PanoramaVertical!!
        }
        _PanoramaVertical = ImageVector.Builder(
            name = "PanoramaVertical",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 880f)
                quadTo(183f, 880f, 171.5f, 868.5f)
                quadTo(160f, 857f, 160f, 840f)
                quadTo(160f, 832f, 169.5f, 804.5f)
                quadTo(179f, 777f, 190f, 731f)
                quadTo(201f, 685f, 210.5f, 622.5f)
                quadTo(220f, 560f, 220f, 480f)
                quadTo(220f, 400f, 210.5f, 337.5f)
                quadTo(201f, 275f, 190f, 229f)
                quadTo(179f, 183f, 169.5f, 155.5f)
                quadTo(160f, 128f, 160f, 120f)
                quadTo(160f, 103f, 171.5f, 91.5f)
                quadTo(183f, 80f, 200f, 80f)
                lineTo(760f, 80f)
                quadTo(777f, 80f, 788.5f, 91.5f)
                quadTo(800f, 103f, 800f, 120f)
                quadTo(800f, 128f, 790.5f, 155.5f)
                quadTo(781f, 183f, 770f, 229f)
                quadTo(759f, 275f, 749.5f, 337.5f)
                quadTo(740f, 400f, 740f, 480f)
                quadTo(740f, 560f, 749.5f, 622.5f)
                quadTo(759f, 685f, 770f, 731f)
                quadTo(781f, 777f, 790.5f, 804.5f)
                quadTo(800f, 832f, 800f, 840f)
                quadTo(800f, 857f, 788.5f, 868.5f)
                quadTo(777f, 880f, 760f, 880f)
                lineTo(200f, 880f)
                close()
                moveTo(280f, 480f)
                quadTo(280f, 567f, 268f, 652.5f)
                quadTo(256f, 738f, 227f, 820f)
                lineTo(732f, 820f)
                quadTo(704f, 738f, 692f, 652.5f)
                quadTo(680f, 567f, 680f, 480f)
                quadTo(680f, 393f, 692f, 307.5f)
                quadTo(704f, 222f, 732f, 140f)
                lineTo(227f, 140f)
                quadTo(256f, 222f, 268f, 307.5f)
                quadTo(280f, 393f, 280f, 480f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _PanoramaVertical!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaVertical: ImageVector? = null
