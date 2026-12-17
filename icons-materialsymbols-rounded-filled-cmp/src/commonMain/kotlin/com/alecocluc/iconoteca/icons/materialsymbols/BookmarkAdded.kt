package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BookmarkAdded: ImageVector
    get() {
        if (_BookmarkAdded != null) {
            return _BookmarkAdded!!
        }
        _BookmarkAdded = ImageVector.Builder(
            name = "BookmarkAdded",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(716f, 270f)
                lineTo(843f, 143f)
                quadTo(852f, 134f, 864f, 134f)
                quadTo(876f, 134f, 885f, 143f)
                quadTo(894f, 152f, 894f, 164.5f)
                quadTo(894f, 177f, 885f, 186f)
                lineTo(737f, 334f)
                quadTo(728f, 343f, 716f, 343f)
                quadTo(704f, 343f, 695f, 334f)
                lineTo(631f, 270f)
                quadTo(622f, 261f, 622f, 249f)
                quadTo(622f, 237f, 631f, 228f)
                quadTo(640f, 219f, 652.5f, 219f)
                quadTo(665f, 219f, 674f, 228f)
                lineTo(716f, 270f)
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
        return _BookmarkAdded!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkAdded: ImageVector? = null
