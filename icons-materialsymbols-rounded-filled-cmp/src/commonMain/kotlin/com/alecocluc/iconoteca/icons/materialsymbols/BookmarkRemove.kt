package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BookmarkRemove: ImageVector
    get() {
        if (_BookmarkRemove != null) {
            return _BookmarkRemove!!
        }
        _BookmarkRemove = ImageVector.Builder(
            name = "BookmarkRemove",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 265f)
                quadTo(627f, 265f, 618.5f, 256.5f)
                quadTo(610f, 248f, 610f, 235f)
                quadTo(610f, 222f, 618.5f, 213.5f)
                quadTo(627f, 205f, 640f, 205f)
                lineTo(820f, 205f)
                quadTo(833f, 205f, 841.5f, 213.5f)
                quadTo(850f, 222f, 850f, 235f)
                quadTo(850f, 248f, 841.5f, 256.5f)
                quadTo(833f, 265f, 820f, 265f)
                lineTo(640f, 265f)
                close()
                moveTo(480f, 720f)
                lineTo(284f, 804f)
                quadTo(254f, 817f, 227f, 799f)
                quadTo(200f, 781f, 200f, 749f)
                lineTo(200f, 175f)
                quadTo(200f, 150f, 217.5f, 132.5f)
                quadTo(235f, 115f, 260f, 115f)
                lineTo(552f, 115f)
                quadTo(566f, 115f, 572.5f, 127f)
                quadTo(579f, 139f, 571f, 151f)
                quadTo(560f, 170f, 555f, 191f)
                quadTo(550f, 212f, 550f, 235f)
                quadTo(550f, 302f, 593f, 352f)
                quadTo(636f, 402f, 700f, 413f)
                quadTo(709f, 414f, 716f, 414.5f)
                quadTo(723f, 415f, 730f, 415f)
                quadTo(742f, 415f, 751f, 423f)
                quadTo(760f, 431f, 760f, 443f)
                lineTo(760f, 749f)
                quadTo(760f, 781f, 733f, 799f)
                quadTo(706f, 817f, 676f, 804f)
                lineTo(480f, 720f)
                close()
            }
        }.build()
        return _BookmarkRemove!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkRemove: ImageVector? = null
