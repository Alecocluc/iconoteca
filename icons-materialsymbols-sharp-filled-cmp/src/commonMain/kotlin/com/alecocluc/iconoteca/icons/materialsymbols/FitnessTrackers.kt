package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.FitnessTrackers: ImageVector
    get() {
        if (_FitnessTrackers != null) {
            return _FitnessTrackers!!
        }
        _FitnessTrackers = ImageVector.Builder(
            name = "FitnessTrackers",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(162f, 880f)
                lineTo(124f, 757f)
                lineTo(80f, 757f)
                lineTo(80f, 203f)
                lineTo(125f, 203f)
                lineTo(162f, 80f)
                lineTo(398f, 80f)
                lineTo(434.9f, 203f)
                lineTo(480f, 203f)
                lineTo(480f, 757f)
                lineTo(436f, 757f)
                lineTo(398f, 880f)
                lineTo(162f, 880f)
                close()
                moveTo(140f, 697f)
                lineTo(420f, 697f)
                lineTo(420f, 263f)
                lineTo(140f, 263f)
                lineTo(140f, 697f)
                close()
                moveTo(565f, 880f)
                lineTo(565f, 346f)
                lineTo(525f, 346f)
                lineTo(525f, 244f)
                lineTo(565f, 244f)
                lineTo(565f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 244f)
                lineTo(919f, 244f)
                lineTo(919f, 346f)
                lineTo(880f, 346f)
                lineTo(880f, 880f)
                lineTo(565f, 880f)
                close()
                moveTo(625f, 325f)
                lineTo(625f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 325f)
                lineTo(625f, 325f)
                close()
                moveTo(625f, 265f)
                lineTo(820f, 265f)
                lineTo(820f, 140f)
                lineTo(625f, 140f)
                lineTo(625f, 265f)
                close()
            }
        }.build()
        return _FitnessTrackers!!
    }

@Suppress("ObjectPropertyName")
private var _FitnessTrackers: ImageVector? = null
