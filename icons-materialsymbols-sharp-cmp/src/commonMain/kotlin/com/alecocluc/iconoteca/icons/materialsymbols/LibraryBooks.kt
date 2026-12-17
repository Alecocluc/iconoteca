package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LibraryBooks: ImageVector
    get() {
        if (_LibraryBooks != null) {
            return _LibraryBooks!!
        }
        _LibraryBooks = ImageVector.Builder(
            name = "LibraryBooks",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(343f, 540f)
                lineTo(568f, 540f)
                lineTo(568f, 480f)
                lineTo(343f, 480f)
                lineTo(343f, 540f)
                close()
                moveTo(343f, 450f)
                lineTo(738f, 450f)
                lineTo(738f, 390f)
                lineTo(343f, 390f)
                lineTo(343f, 450f)
                close()
                moveTo(343f, 360f)
                lineTo(738f, 360f)
                lineTo(738f, 300f)
                lineTo(343f, 300f)
                lineTo(343f, 360f)
                close()
                moveTo(200f, 760f)
                lineTo(200f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(260f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 700f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(260f, 140f)
                lineTo(260f, 700f)
                lineTo(260f, 140f)
                close()
            }
        }.build()
        return _LibraryBooks!!
    }

@Suppress("ObjectPropertyName")
private var _LibraryBooks: ImageVector? = null
