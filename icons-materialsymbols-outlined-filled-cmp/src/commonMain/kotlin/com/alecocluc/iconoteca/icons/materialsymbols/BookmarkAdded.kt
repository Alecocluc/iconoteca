package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BookmarkAdded: ImageVector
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
                moveTo(716f, 355f)
                lineTo(610f, 249f)
                lineTo(652f, 206f)
                lineTo(716f, 270f)
                lineTo(864f, 121f)
                lineTo(907f, 164f)
                lineTo(716f, 355f)
                close()
                moveTo(200f, 840f)
                lineTo(200f, 175f)
                quadTo(200f, 151f, 218f, 133f)
                quadTo(236f, 115f, 260f, 115f)
                lineTo(596f, 115f)
                quadTo(573f, 141f, 561.5f, 170.5f)
                quadTo(550f, 200f, 550f, 235f)
                quadTo(550f, 302f, 593f, 352f)
                quadTo(636f, 402f, 700f, 413f)
                quadTo(717f, 415f, 730f, 415f)
                quadTo(743f, 415f, 760f, 413f)
                lineTo(760f, 840f)
                lineTo(480f, 720f)
                lineTo(200f, 840f)
                close()
            }
        }.build()
        return _BookmarkAdded!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkAdded: ImageVector? = null
