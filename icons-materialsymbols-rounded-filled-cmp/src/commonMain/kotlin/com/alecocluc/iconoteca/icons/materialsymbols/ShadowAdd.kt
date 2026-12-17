package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShadowAdd: ImageVector
    get() {
        if (_ShadowAdd != null) {
            return _ShadowAdd!!
        }
        _ShadowAdd = ImageVector.Builder(
            name = "ShadowAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(530f, 430f)
                lineTo(440f, 430f)
                quadTo(427.25f, 430f, 418.63f, 421.32f)
                quadTo(410f, 412.65f, 410f, 399.82f)
                quadTo(410f, 387f, 418.63f, 378.5f)
                quadTo(427.25f, 370f, 440f, 370f)
                lineTo(530f, 370f)
                lineTo(530f, 280f)
                quadTo(530f, 267.25f, 538.68f, 258.62f)
                quadTo(547.35f, 250f, 560.18f, 250f)
                quadTo(573f, 250f, 581.5f, 258.62f)
                quadTo(590f, 267.25f, 590f, 280f)
                lineTo(590f, 370f)
                lineTo(680f, 370f)
                quadTo(692.75f, 370f, 701.38f, 378.68f)
                quadTo(710f, 387.35f, 710f, 400.18f)
                quadTo(710f, 413f, 701.38f, 421.5f)
                quadTo(692.75f, 430f, 680f, 430f)
                lineTo(590f, 430f)
                lineTo(590f, 520f)
                quadTo(590f, 532.75f, 581.32f, 541.37f)
                quadTo(572.65f, 550f, 559.82f, 550f)
                quadTo(547f, 550f, 538.5f, 541.37f)
                quadTo(530f, 532.75f, 530f, 520f)
                lineTo(530f, 430f)
                close()
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 312f)
                quadTo(80f, 288f, 98f, 270f)
                quadTo(116f, 252f, 140f, 252f)
                lineTo(252f, 252f)
                lineTo(252f, 140f)
                quadTo(252f, 116f, 270f, 98f)
                quadTo(288f, 80f, 312f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 648f)
                quadTo(880f, 672f, 862f, 690f)
                quadTo(844f, 708f, 820f, 708f)
                lineTo(708f, 708f)
                lineTo(708f, 820f)
                quadTo(708f, 844f, 690f, 862f)
                quadTo(672f, 880f, 648f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(312f, 648f)
                lineTo(820f, 648f)
                lineTo(820f, 140f)
                lineTo(312f, 140f)
                lineTo(312f, 648f)
                close()
            }
        }.build()
        return _ShadowAdd!!
    }

@Suppress("ObjectPropertyName")
private var _ShadowAdd: ImageVector? = null
