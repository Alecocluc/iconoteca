package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FitnessTracker: ImageVector
    get() {
        if (_FitnessTracker != null) {
            return _FitnessTracker!!
        }
        _FitnessTracker = ImageVector.Builder(
            name = "FitnessTracker",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 880f)
                quadTo(374f, 880f, 366f, 874.5f)
                quadTo(358f, 869f, 355f, 859f)
                lineTo(319f, 741f)
                quadTo(301f, 729f, 290.5f, 709.5f)
                quadTo(280f, 690f, 280f, 667f)
                lineTo(280f, 293f)
                quadTo(280f, 270f, 291f, 250f)
                quadTo(302f, 230f, 320f, 218f)
                lineTo(356f, 101f)
                quadTo(359f, 91f, 366.5f, 85.5f)
                quadTo(374f, 80f, 384f, 80f)
                lineTo(576f, 80f)
                quadTo(586f, 80f, 593.5f, 85.5f)
                quadTo(601f, 91f, 604f, 101f)
                lineTo(640f, 218f)
                quadTo(658f, 230f, 669f, 250f)
                quadTo(680f, 270f, 680f, 293f)
                lineTo(680f, 667f)
                quadTo(680f, 690f, 669.5f, 709.5f)
                quadTo(659f, 729f, 641f, 741f)
                lineTo(605f, 859f)
                quadTo(602f, 869f, 594f, 874.5f)
                quadTo(586f, 880f, 576f, 880f)
                lineTo(384f, 880f)
                close()
                moveTo(406f, 820f)
                lineTo(553f, 820f)
                lineTo(573f, 757f)
                lineTo(386f, 757f)
                lineTo(406f, 820f)
                close()
                moveTo(370f, 697f)
                lineTo(590f, 697f)
                quadTo(603f, 697f, 611.5f, 688.5f)
                quadTo(620f, 680f, 620f, 667f)
                lineTo(620f, 293f)
                quadTo(620f, 280f, 611.5f, 271.5f)
                quadTo(603f, 263f, 590f, 263f)
                lineTo(370f, 263f)
                quadTo(357f, 263f, 348.5f, 271.5f)
                quadTo(340f, 280f, 340f, 293f)
                lineTo(340f, 667f)
                quadTo(340f, 680f, 348.5f, 688.5f)
                quadTo(357f, 697f, 370f, 697f)
                close()
                moveTo(387f, 203f)
                lineTo(572f, 203f)
                lineTo(553f, 140f)
                lineTo(406f, 140f)
                lineTo(387f, 203f)
                close()
                moveTo(479f, 757f)
                close()
                moveTo(479f, 203f)
                close()
            }
        }.build()
        return _FitnessTracker!!
    }

@Suppress("ObjectPropertyName")
private var _FitnessTracker: ImageVector? = null
