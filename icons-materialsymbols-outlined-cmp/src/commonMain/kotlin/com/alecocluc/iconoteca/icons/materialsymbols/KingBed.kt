package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.KingBed: ImageVector
    get() {
        if (_KingBed != null) {
            return _KingBed!!
        }
        _KingBed = ImageVector.Builder(
            name = "KingBed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 760f)
                lineTo(145.7f, 760f)
                lineTo(126f, 680f)
                lineTo(80f, 680f)
                lineTo(80f, 466f)
                quadTo(80f, 440.1f, 97f, 422.05f)
                quadTo(114f, 404f, 140f, 404f)
                lineTo(166f, 404f)
                lineTo(166f, 260f)
                quadTo(166f, 235.25f, 183.63f, 217.62f)
                quadTo(201.25f, 200f, 226f, 200f)
                lineTo(733f, 200f)
                quadTo(757.75f, 200f, 775.38f, 217.62f)
                quadTo(793f, 235.25f, 793f, 260f)
                lineTo(793f, 404f)
                lineTo(820f, 404f)
                quadTo(844.75f, 404f, 862.38f, 421.62f)
                quadTo(880f, 439.25f, 880f, 464f)
                lineTo(880f, 680f)
                lineTo(834f, 680f)
                lineTo(814.22f, 760f)
                lineTo(783.78f, 760f)
                lineTo(764f, 680f)
                lineTo(197f, 680f)
                lineTo(176f, 760f)
                close()
                moveTo(510f, 404f)
                lineTo(733f, 404f)
                lineTo(733f, 260f)
                lineTo(510f, 260f)
                lineTo(510f, 404f)
                close()
                moveTo(226f, 404f)
                lineTo(450f, 404f)
                lineTo(450f, 260f)
                lineTo(226f, 260f)
                lineTo(226f, 404f)
                close()
                moveTo(140f, 620f)
                lineTo(820f, 620f)
                lineTo(820f, 464f)
                lineTo(140f, 464f)
                lineTo(140f, 620f)
                close()
                moveTo(820f, 620f)
                lineTo(140f, 620f)
                lineTo(820f, 620f)
                close()
            }
        }.build()
        return _KingBed!!
    }

@Suppress("ObjectPropertyName")
private var _KingBed: ImageVector? = null
