package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LibraryMusic: ImageVector
    get() {
        if (_LibraryMusic != null) {
            return _LibraryMusic!!
        }
        _LibraryMusic = ImageVector.Builder(
            name = "LibraryMusic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(486f, 627f)
                quadTo(527f, 627f, 556f, 598.58f)
                quadTo(585f, 570.16f, 585f, 529f)
                lineTo(585f, 277f)
                lineTo(701f, 277f)
                lineTo(701f, 217f)
                lineTo(545f, 217f)
                lineTo(545f, 454f)
                quadTo(534f, 445f, 518.68f, 440f)
                quadTo(503.36f, 435f, 486f, 435f)
                quadTo(446.94f, 435f, 419.97f, 462.37f)
                quadTo(393f, 489.73f, 393f, 529.37f)
                quadTo(393f, 569f, 419.97f, 598f)
                quadTo(446.94f, 627f, 486f, 627f)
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
        return _LibraryMusic!!
    }

@Suppress("ObjectPropertyName")
private var _LibraryMusic: ImageVector? = null
