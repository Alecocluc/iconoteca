package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.OpenJam: ImageVector
    get() {
        if (_OpenJam != null) {
            return _OpenJam!!
        }
        _OpenJam = ImageVector.Builder(
            name = "OpenJam",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 840f)
                quadTo(257f, 840f, 248.5f, 831.5f)
                quadTo(240f, 823f, 240f, 810f)
                quadTo(240f, 797f, 248.5f, 788.5f)
                quadTo(257f, 780f, 270f, 780f)
                lineTo(510f, 780f)
                lineTo(510f, 441f)
                lineTo(565f, 496f)
                quadTo(575f, 506f, 588f, 506f)
                quadTo(601f, 506f, 611f, 496f)
                quadTo(621f, 486f, 621f, 473f)
                quadTo(621f, 460f, 611f, 450f)
                lineTo(501f, 340f)
                quadTo(492f, 331f, 480f, 331f)
                quadTo(468f, 331f, 459f, 340f)
                lineTo(349f, 450f)
                quadTo(339f, 460f, 339f, 473f)
                quadTo(339f, 486f, 349f, 496f)
                quadTo(359f, 506f, 372f, 506f)
                quadTo(385f, 506f, 395f, 496f)
                lineTo(450f, 441f)
                lineTo(450f, 632f)
                lineTo(140f, 632f)
                quadTo(116f, 632f, 98f, 614f)
                quadTo(80f, 596f, 80f, 572f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 572f)
                quadTo(880f, 596f, 862f, 614f)
                quadTo(844f, 632f, 820f, 632f)
                lineTo(610f, 632f)
                lineTo(610f, 780f)
                lineTo(690f, 780f)
                quadTo(703f, 780f, 711.5f, 788.5f)
                quadTo(720f, 797f, 720f, 810f)
                quadTo(720f, 823f, 711.5f, 831.5f)
                quadTo(703f, 840f, 690f, 840f)
                lineTo(270f, 840f)
                close()
            }
        }.build()
        return _OpenJam!!
    }

@Suppress("ObjectPropertyName")
private var _OpenJam: ImageVector? = null
