package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LibraryAddCheck: ImageVector
    get() {
        if (_LibraryAddCheck != null) {
            return _LibraryAddCheck!!
        }
        _LibraryAddCheck = ImageVector.Builder(
            name = "LibraryAddCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(490f, 577f)
                lineTo(718f, 349f)
                lineTo(676f, 308f)
                lineTo(491f, 494f)
                lineTo(394f, 397f)
                lineTo(352f, 439f)
                lineTo(490f, 577f)
                close()
                moveTo(260f, 760f)
                quadTo(236f, 760f, 218f, 742f)
                quadTo(200f, 724f, 200f, 700f)
                lineTo(200f, 140f)
                quadTo(200f, 116f, 218f, 98f)
                quadTo(236f, 80f, 260f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(260f, 760f)
                close()
                moveTo(260f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 700f)
                close()
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(260f, 140f)
                lineTo(260f, 700f)
                lineTo(260f, 140f)
                close()
            }
        }.build()
        return _LibraryAddCheck!!
    }

@Suppress("ObjectPropertyName")
private var _LibraryAddCheck: ImageVector? = null
