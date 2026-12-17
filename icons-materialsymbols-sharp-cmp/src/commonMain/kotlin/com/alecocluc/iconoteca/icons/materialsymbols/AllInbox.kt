package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.AllInbox: ImageVector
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
                quadTo(578f, 564f, 605.02f, 538.44f)
                quadTo(632.04f, 512.89f, 632.04f, 477f)
                lineTo(820f, 477f)
                lineTo(820f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 477f)
                lineTo(448f, 477f)
                quadTo(448f, 512.89f, 475.02f, 538.44f)
                quadTo(502.05f, 564f, 540f, 564f)
                close()
                moveTo(200f, 760f)
                lineTo(200f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(80f, 880f)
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
