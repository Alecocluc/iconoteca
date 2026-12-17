package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ShadowMinus: ImageVector
    get() {
        if (_ShadowMinus != null) {
            return _ShadowMinus!!
        }
        _ShadowMinus = ImageVector.Builder(
            name = "ShadowMinus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 252f)
                lineTo(252f, 252f)
                lineTo(252f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 708f)
                lineTo(708f, 708f)
                lineTo(708f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(312f, 648f)
                lineTo(820f, 648f)
                lineTo(820f, 140f)
                lineTo(312f, 140f)
                lineTo(312f, 648f)
                close()
                moveTo(410f, 430f)
                lineTo(410f, 370f)
                lineTo(710f, 370f)
                lineTo(710f, 430f)
                lineTo(410f, 430f)
                close()
            }
        }.build()
        return _ShadowMinus!!
    }

@Suppress("ObjectPropertyName")
private var _ShadowMinus: ImageVector? = null
