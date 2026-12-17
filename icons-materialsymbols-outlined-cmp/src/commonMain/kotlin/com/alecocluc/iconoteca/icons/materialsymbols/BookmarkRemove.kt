package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BookmarkRemove: ImageVector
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
                moveTo(850f, 265f)
                lineTo(610f, 265f)
                lineTo(610f, 205f)
                lineTo(850f, 205f)
                lineTo(850f, 265f)
                close()
                moveTo(200f, 840f)
                lineTo(200f, 175f)
                quadTo(200f, 151f, 218f, 133f)
                quadTo(236f, 115f, 260f, 115f)
                lineTo(550f, 115f)
                lineTo(550f, 175f)
                lineTo(260f, 175f)
                lineTo(260f, 749f)
                lineTo(480f, 656f)
                lineTo(700f, 749f)
                lineTo(700f, 415f)
                lineTo(760f, 415f)
                lineTo(760f, 840f)
                lineTo(480f, 720f)
                lineTo(200f, 840f)
                close()
                moveTo(260f, 175f)
                lineTo(550f, 175f)
                lineTo(260f, 175f)
                close()
            }
        }.build()
        return _BookmarkRemove!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkRemove: ImageVector? = null
