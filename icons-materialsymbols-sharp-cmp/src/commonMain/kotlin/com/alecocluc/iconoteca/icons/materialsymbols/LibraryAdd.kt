package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LibraryAdd: ImageVector
    get() {
        if (_LibraryAdd != null) {
            return _LibraryAdd!!
        }
        _LibraryAdd = ImageVector.Builder(
            name = "LibraryAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(510f, 582f)
                lineTo(570f, 582f)
                lineTo(570f, 450f)
                lineTo(702f, 450f)
                lineTo(702f, 390f)
                lineTo(570f, 390f)
                lineTo(570f, 258f)
                lineTo(510f, 258f)
                lineTo(510f, 390f)
                lineTo(378f, 390f)
                lineTo(378f, 450f)
                lineTo(510f, 450f)
                lineTo(510f, 582f)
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
        return _LibraryAdd!!
    }

@Suppress("ObjectPropertyName")
private var _LibraryAdd: ImageVector? = null
