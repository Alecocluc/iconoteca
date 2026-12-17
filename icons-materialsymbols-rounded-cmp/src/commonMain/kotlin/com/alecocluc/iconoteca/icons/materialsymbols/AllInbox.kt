package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AllInbox: ImageVector
    get() {
        if (_AllInbox != null) {
            return _AllInbox!!
        }
        _AllInbox = ImageVector.Builder(
            name = "AllInbox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 537f)
                lineTo(676f, 537f)
                quadTo(658f, 577f, 621.5f, 600.5f)
                quadTo(585f, 624f, 540f, 624f)
                quadTo(495f, 624f, 459f, 600.5f)
                quadTo(423f, 577f, 404f, 537f)
                lineTo(260f, 537f)
                lineTo(260f, 700f)
                close()
                moveTo(540f, 564f)
                quadTo(571f, 564f, 595.5f, 546.5f)
                quadTo(620f, 529f, 627f, 500f)
                quadTo(629f, 489f, 637.25f, 483f)
                quadTo(645.5f, 477f, 656f, 477f)
                lineTo(820f, 477f)
                lineTo(820f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 477f)
                lineTo(424f, 477f)
                quadTo(434.5f, 477f, 442.75f, 483f)
                quadTo(451f, 489f, 453f, 500f)
                quadTo(460f, 529f, 485f, 546.5f)
                quadTo(510f, 564f, 540f, 564f)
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
                moveTo(260f, 700f)
                lineTo(820f, 700f)
                lineTo(260f, 700f)
                close()
            }
        }.build()
        return _AllInbox!!
    }

@Suppress("ObjectPropertyName")
private var _AllInbox: ImageVector? = null
