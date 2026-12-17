package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CardMembership: ImageVector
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
                moveTo(140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 620f)
                quadTo(880f, 644f, 862f, 662f)
                quadTo(844f, 680f, 820f, 680f)
                lineTo(626f, 680f)
                lineTo(626f, 831f)
                quadTo(626f, 848f, 611.5f, 857f)
                quadTo(597f, 866f, 582f, 858f)
                lineTo(494f, 813f)
                quadTo(487f, 810f, 480f, 810f)
                quadTo(473f, 810f, 466f, 813f)
                lineTo(378f, 858f)
                quadTo(363f, 866f, 348.5f, 857f)
                quadTo(334f, 848f, 334f, 831f)
                lineTo(334f, 680f)
                lineTo(140f, 680f)
                quadTo(116f, 680f, 98f, 662f)
                quadTo(80f, 644f, 80f, 620f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                close()
                moveTo(140f, 517f)
                lineTo(820f, 517f)
                lineTo(820f, 409f)
                lineTo(140f, 409f)
                lineTo(140f, 517f)
                close()
            }
        }.build()
        return _CardMembership!!
    }

@Suppress("ObjectPropertyName")
private var _CardMembership: ImageVector? = null
