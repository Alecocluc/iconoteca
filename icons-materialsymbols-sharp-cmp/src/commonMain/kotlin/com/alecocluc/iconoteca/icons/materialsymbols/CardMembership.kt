package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CardMembership: ImageVector
    get() {
        if (_CardMembership != null) {
            return _CardMembership!!
        }
        _CardMembership = ImageVector.Builder(
            name = "CardMembership",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 620f)
                lineTo(820f, 620f)
                lineTo(820f, 517f)
                lineTo(140f, 517f)
                lineTo(140f, 620f)
                close()
                moveTo(334f, 880f)
                lineTo(334f, 680f)
                lineTo(80f, 680f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 680f)
                lineTo(626f, 680f)
                lineTo(626f, 880f)
                lineTo(480f, 806f)
                lineTo(334f, 880f)
                close()
                moveTo(140f, 409f)
                lineTo(820f, 409f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 409f)
                close()
                moveTo(140f, 620f)
                lineTo(140f, 140f)
                lineTo(140f, 620f)
                close()
            }
        }.build()
        return _CardMembership!!
    }

@Suppress("ObjectPropertyName")
private var _CardMembership: ImageVector? = null
