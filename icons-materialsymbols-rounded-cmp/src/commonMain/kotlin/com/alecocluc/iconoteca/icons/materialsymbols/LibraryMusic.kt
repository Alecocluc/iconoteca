package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LibraryMusic: ImageVector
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
                lineTo(671f, 277f)
                quadTo(683.75f, 277f, 692.38f, 268.32f)
                quadTo(701f, 259.65f, 701f, 246.82f)
                quadTo(701f, 234f, 692.38f, 225.5f)
                quadTo(683.75f, 217f, 671f, 217f)
                lineTo(575f, 217f)
                quadTo(562.25f, 217f, 553.63f, 225.62f)
                quadTo(545f, 234.25f, 545f, 247f)
                lineTo(545f, 454f)
                quadTo(534f, 445f, 518.68f, 440f)
                quadTo(503.36f, 435f, 486f, 435f)
                quadTo(446.94f, 435f, 419.97f, 462.37f)
                quadTo(393f, 489.73f, 393f, 529.37f)
                quadTo(393f, 569f, 419.97f, 598f)
                quadTo(446.94f, 627f, 486f, 627f)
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
                lineTo(80f, 230f)
                quadTo(80f, 217.25f, 88.68f, 208.62f)
                quadTo(97.35f, 200f, 110.18f, 200f)
                quadTo(123f, 200f, 131.5f, 208.62f)
                quadTo(140f, 217.25f, 140f, 230f)
                lineTo(140f, 820f)
                lineTo(730f, 820f)
                quadTo(742.75f, 820f, 751.38f, 828.68f)
                quadTo(760f, 837.35f, 760f, 850.18f)
                quadTo(760f, 863f, 751.38f, 871.5f)
                quadTo(742.75f, 880f, 730f, 880f)
                lineTo(140f, 880f)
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
