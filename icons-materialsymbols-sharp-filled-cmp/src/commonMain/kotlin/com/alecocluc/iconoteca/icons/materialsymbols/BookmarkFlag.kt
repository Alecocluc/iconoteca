package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BookmarkFlag: ImageVector
    get() {
        if (_BookmarkFlag != null) {
            return _BookmarkFlag!!
        }
        _BookmarkFlag = ImageVector.Builder(
            name = "BookmarkFlag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(385f, 555f)
                lineTo(435f, 555f)
                lineTo(435f, 435f)
                lineTo(610f, 435f)
                lineTo(553.75f, 360f)
                lineTo(610f, 285f)
                lineTo(385f, 285f)
                lineTo(385f, 555f)
                close()
                moveTo(200f, 840f)
                lineTo(200f, 115f)
                lineTo(760f, 115f)
                lineTo(760f, 840f)
                lineTo(480f, 720f)
                lineTo(200f, 840f)
                close()
            }
        }.build()
        return _BookmarkFlag!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkFlag: ImageVector? = null
