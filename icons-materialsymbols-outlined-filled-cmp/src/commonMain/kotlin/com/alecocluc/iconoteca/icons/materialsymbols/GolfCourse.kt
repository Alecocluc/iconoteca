package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GolfCourse: ImageVector
    get() {
        if (_GolfCourse != null) {
            return _GolfCourse!!
        }
        _GolfCourse = ImageVector.Builder(
            name = "GolfCourse",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(791f, 837f)
                quadTo(771f, 837f, 756.5f, 822.5f)
                quadTo(742f, 808f, 742f, 788f)
                quadTo(742f, 768f, 756.5f, 753.5f)
                quadTo(771f, 739f, 791f, 739f)
                quadTo(811f, 739f, 825.5f, 753.5f)
                quadTo(840f, 768f, 840f, 788f)
                quadTo(840f, 808f, 825.5f, 822.5f)
                quadTo(811f, 837f, 791f, 837f)
                close()
                moveTo(396f, 880f)
                quadTo(299f, 880f, 229.5f, 861f)
                quadTo(160f, 842f, 160f, 811f)
                quadTo(160f, 790f, 200f, 771.5f)
                quadTo(240f, 753f, 294f, 744f)
                lineTo(294f, 820f)
                lineTo(366f, 820f)
                lineTo(366f, 80f)
                lineTo(658f, 222f)
                lineTo(426f, 344f)
                lineTo(426f, 740f)
                quadTo(516f, 745f, 574f, 765f)
                quadTo(632f, 785f, 632f, 811f)
                quadTo(632f, 842f, 562.5f, 861f)
                quadTo(493f, 880f, 396f, 880f)
                close()
            }
        }.build()
        return _GolfCourse!!
    }

@Suppress("ObjectPropertyName")
private var _GolfCourse: ImageVector? = null
