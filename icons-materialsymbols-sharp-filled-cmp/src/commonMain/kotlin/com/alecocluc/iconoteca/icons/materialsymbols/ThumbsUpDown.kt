package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ThumbsUpDown: ImageVector
    get() {
        if (_ThumbsUpDown != null) {
            return _ThumbsUpDown!!
        }
        _ThumbsUpDown = ImageVector.Builder(
            name = "ThumbsUpDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 560f)
                lineTo(0f, 209f)
                lineTo(209f, 0f)
                lineTo(248f, 44f)
                lineTo(214f, 200f)
                lineTo(480f, 200f)
                lineTo(480f, 302f)
                lineTo(371f, 560f)
                lineTo(0f, 560f)
                close()
                moveTo(751f, 960f)
                lineTo(712f, 916f)
                lineTo(746f, 760f)
                lineTo(480f, 760f)
                lineTo(480f, 658f)
                lineTo(589f, 400f)
                lineTo(960f, 400f)
                lineTo(960f, 751f)
                lineTo(751f, 960f)
                close()
            }
        }.build()
        return _ThumbsUpDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbsUpDown: ImageVector? = null
