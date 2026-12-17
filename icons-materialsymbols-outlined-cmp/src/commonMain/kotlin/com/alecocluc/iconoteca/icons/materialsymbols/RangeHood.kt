package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.RangeHood: ImageVector
    get() {
        if (_RangeHood != null) {
            return _RangeHood!!
        }
        _RangeHood = ImageVector.Builder(
            name = "RangeHood",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(115.25f, 800f, 97.63f, 782.37f)
                quadTo(80f, 764.75f, 80f, 740f)
                lineTo(80f, 552f)
                quadTo(80f, 536f, 86.5f, 521.5f)
                quadTo(93f, 507f, 104f, 496f)
                lineTo(280f, 320f)
                lineTo(280f, 120f)
                lineTo(680f, 120f)
                lineTo(680f, 320f)
                lineTo(862f, 502f)
                quadTo(870f, 510f, 875f, 521.28f)
                quadTo(880f, 532.56f, 880f, 545f)
                lineTo(880f, 740f)
                quadTo(880f, 764.75f, 862.38f, 782.37f)
                quadTo(844.75f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(192f, 492f)
                lineTo(768f, 492f)
                lineTo(620f, 344f)
                lineTo(620f, 180f)
                lineTo(340f, 180f)
                lineTo(340f, 344f)
                lineTo(192f, 492f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 552f)
                lineTo(140f, 552f)
                lineTo(140f, 740f)
                close()
                moveTo(400f, 666f)
                lineTo(400f, 626f)
                lineTo(560f, 626f)
                lineTo(560f, 666f)
                lineTo(400f, 666f)
                close()
            }
        }.build()
        return _RangeHood!!
    }

@Suppress("ObjectPropertyName")
private var _RangeHood: ImageVector? = null
