package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BookmarkAdded: ImageVector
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
                quadTo(851.8f, 134f, 863.9f, 134f)
                quadTo(876f, 134f, 885f, 143.05f)
                quadTo(894f, 152.11f, 894f, 164.55f)
                quadTo(894f, 177f, 885f, 186f)
                lineTo(737f, 334f)
                quadTo(728f, 343f, 716f, 343f)
                quadTo(704f, 343f, 695f, 334f)
                lineTo(631f, 270f)
                quadTo(622f, 261f, 622f, 248.84f)
                quadTo(622f, 236.68f, 630.61f, 227.84f)
                quadTo(640f, 219f, 652.47f, 219f)
                quadTo(664.93f, 219f, 674f, 228f)
                lineTo(716f, 270f)
                close()
                moveTo(480f, 720f)
                lineTo(284f, 804f)
                quadTo(254f, 817f, 227f, 799.24f)
                quadTo(200f, 781.49f, 200f, 749f)
                lineTo(200f, 175f)
                quadTo(200f, 151f, 218f, 133f)
                quadTo(236f, 115f, 260f, 115f)
                lineTo(520f, 115f)
                quadTo(532.75f, 115f, 541.38f, 123.68f)
                quadTo(550f, 132.35f, 550f, 145.18f)
                quadTo(550f, 158f, 541.38f, 166.5f)
                quadTo(532.75f, 175f, 520f, 175f)
                lineTo(260f, 175f)
                lineTo(260f, 749f)
                lineTo(480f, 656f)
                lineTo(700f, 749f)
                lineTo(700f, 445f)
                quadTo(700f, 432.25f, 708.68f, 423.62f)
                quadTo(717.35f, 415f, 730.18f, 415f)
                quadTo(743f, 415f, 751.5f, 423.62f)
                quadTo(760f, 432.25f, 760f, 445f)
                lineTo(760f, 749f)
                quadTo(760f, 781.49f, 733f, 799.24f)
                quadTo(706f, 817f, 676f, 804f)
                lineTo(480f, 720f)
                close()
                moveTo(480f, 175f)
                lineTo(260f, 175f)
                lineTo(550f, 175f)
                lineTo(480f, 175f)
                close()
            }
        }.build()
        return _BookmarkAdded!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkAdded: ImageVector? = null
