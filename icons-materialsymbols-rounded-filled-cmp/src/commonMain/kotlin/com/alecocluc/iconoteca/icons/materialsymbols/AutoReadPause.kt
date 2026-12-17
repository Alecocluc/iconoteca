package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AutoReadPause: ImageVector
    get() {
        if (_AutoReadPause != null) {
            return _AutoReadPause!!
        }
        _AutoReadPause = ImageVector.Builder(
            name = "AutoReadPause",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(421.5f, 551.5f)
                quadTo(430f, 543f, 430f, 530f)
                lineTo(430f, 270f)
                quadTo(430f, 257f, 421.5f, 248.5f)
                quadTo(413f, 240f, 400f, 240f)
                quadTo(387f, 240f, 378.5f, 248.5f)
                quadTo(370f, 257f, 370f, 270f)
                lineTo(370f, 530f)
                quadTo(370f, 543f, 378.5f, 551.5f)
                quadTo(387f, 560f, 400f, 560f)
                quadTo(413f, 560f, 421.5f, 551.5f)
                close()
                moveTo(581.5f, 551.5f)
                quadTo(590f, 543f, 590f, 530f)
                lineTo(590f, 270f)
                quadTo(590f, 257f, 581.5f, 248.5f)
                quadTo(573f, 240f, 560f, 240f)
                quadTo(547f, 240f, 538.5f, 248.5f)
                quadTo(530f, 257f, 530f, 270f)
                lineTo(530f, 530f)
                quadTo(530f, 543f, 538.5f, 551.5f)
                quadTo(547f, 560f, 560f, 560f)
                quadTo(573f, 560f, 581.5f, 551.5f)
                close()
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.5f)
                quadTo(80f, 828f, 80f, 808f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                close()
            }
        }.build()
        return _AutoReadPause!!
    }

@Suppress("ObjectPropertyName")
private var _AutoReadPause: ImageVector? = null
