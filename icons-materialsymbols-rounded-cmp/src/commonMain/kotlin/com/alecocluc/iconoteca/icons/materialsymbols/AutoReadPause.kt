package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AutoReadPause: ImageVector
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
                moveTo(421.5f, 551.37f)
                quadTo(430f, 542.75f, 430f, 530f)
                lineTo(430f, 270f)
                quadTo(430f, 257.25f, 421.32f, 248.62f)
                quadTo(412.65f, 240f, 399.82f, 240f)
                quadTo(387f, 240f, 378.5f, 248.62f)
                quadTo(370f, 257.25f, 370f, 270f)
                lineTo(370f, 530f)
                quadTo(370f, 542.75f, 378.68f, 551.37f)
                quadTo(387.35f, 560f, 400.18f, 560f)
                quadTo(413f, 560f, 421.5f, 551.37f)
                close()
                moveTo(581.5f, 551.37f)
                quadTo(590f, 542.75f, 590f, 530f)
                lineTo(590f, 270f)
                quadTo(590f, 257.25f, 581.32f, 248.62f)
                quadTo(572.65f, 240f, 559.82f, 240f)
                quadTo(547f, 240f, 538.5f, 248.62f)
                quadTo(530f, 257.25f, 530f, 270f)
                lineTo(530f, 530f)
                quadTo(530f, 542.75f, 538.68f, 551.37f)
                quadTo(547.35f, 560f, 560.18f, 560f)
                quadTo(573f, 560f, 581.5f, 551.37f)
                close()
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.34f)
                quadTo(80f, 827.69f, 80f, 808f)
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
                moveTo(214f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _AutoReadPause!!
    }

@Suppress("ObjectPropertyName")
private var _AutoReadPause: ImageVector? = null
