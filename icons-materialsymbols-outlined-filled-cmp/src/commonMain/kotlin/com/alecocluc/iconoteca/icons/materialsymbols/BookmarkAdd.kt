package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BookmarkAdd: ImageVector
    get() {
        if (_BookmarkAdd != null) {
            return _BookmarkAdd!!
        }
        _BookmarkAdd = ImageVector.Builder(
            name = "BookmarkAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(700f, 355f)
                lineTo(700f, 265f)
                lineTo(610f, 265f)
                lineTo(610f, 205f)
                lineTo(700f, 205f)
                lineTo(700f, 115f)
                lineTo(760f, 115f)
                lineTo(760f, 205f)
                lineTo(850f, 205f)
                lineTo(850f, 265f)
                lineTo(760f, 265f)
                lineTo(760f, 355f)
                lineTo(700f, 355f)
                close()
            }
        }.build()
        return _BookmarkAdd!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkAdd: ImageVector? = null
