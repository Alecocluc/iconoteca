package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.KingBed: ImageVector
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
                lineTo(80f, 404f)
                lineTo(166f, 404f)
                lineTo(166f, 200f)
                lineTo(793f, 200f)
                lineTo(793f, 404f)
                lineTo(880f, 404f)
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
