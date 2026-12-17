package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SetMeal: ImageVector
    get() {
        if (_SetMeal != null) {
            return _SetMeal!!
        }
        _SetMeal = ImageVector.Builder(
            name = "SetMeal",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 600f)
                quadTo(75f, 600f, 57.5f, 582.5f)
                quadTo(40f, 565f, 40f, 540f)
                lineTo(40f, 140f)
                quadTo(40f, 115f, 57.5f, 97.5f)
                quadTo(75f, 80f, 100f, 80f)
                lineTo(860f, 80f)
                quadTo(885f, 80f, 902.5f, 97.5f)
                quadTo(920f, 115f, 920f, 140f)
                lineTo(920f, 540f)
                quadTo(920f, 565f, 902.5f, 582.5f)
                quadTo(885f, 600f, 860f, 600f)
                lineTo(100f, 600f)
                close()
                moveTo(812f, 704f)
                lineTo(153f, 738f)
                quadTo(140f, 739f, 131f, 731f)
                quadTo(122f, 723f, 121f, 710f)
                quadTo(120f, 697f, 128.5f, 688f)
                quadTo(137f, 679f, 150f, 678f)
                lineTo(809f, 644f)
                quadTo(822f, 643f, 831f, 651f)
                quadTo(840f, 659f, 841f, 672f)
                quadTo(842f, 685f, 833.5f, 694f)
                quadTo(825f, 703f, 812f, 704f)
                close()
                moveTo(810f, 839f)
                lineTo(150f, 839f)
                quadTo(137f, 839f, 128.5f, 830.5f)
                quadTo(120f, 822f, 120f, 809f)
                quadTo(120f, 796f, 128.5f, 787.5f)
                quadTo(137f, 779f, 150f, 779f)
                lineTo(810f, 779f)
                quadTo(823f, 779f, 831.5f, 787.5f)
                quadTo(840f, 796f, 840f, 809f)
                quadTo(840f, 822f, 831.5f, 830.5f)
                quadTo(823f, 839f, 810f, 839f)
                close()
                moveTo(420f, 450f)
                quadTo(491f, 450f, 556.5f, 425.5f)
                quadTo(622f, 401f, 672f, 350f)
                quadTo(676f, 379f, 697.5f, 398.5f)
                quadTo(719f, 418f, 749f, 425f)
                quadTo(757f, 427f, 768.5f, 426.5f)
                quadTo(780f, 426f, 780f, 412f)
                lineTo(780f, 268f)
                quadTo(780f, 254f, 768.5f, 253.5f)
                quadTo(757f, 253f, 749f, 255f)
                quadTo(718f, 263f, 696f, 282f)
                quadTo(674f, 301f, 671f, 331f)
                quadTo(620f, 282f, 555.5f, 256f)
                quadTo(491f, 230f, 420f, 230f)
                quadTo(344f, 230f, 284.5f, 253f)
                quadTo(225f, 276f, 172f, 330f)
                quadTo(170f, 332f, 168f, 340f)
                quadTo(168f, 342f, 172f, 350f)
                quadTo(225f, 404f, 284.5f, 427f)
                quadTo(344f, 450f, 420f, 450f)
                close()
            }
        }.build()
        return _SetMeal!!
    }

@Suppress("ObjectPropertyName")
private var _SetMeal: ImageVector? = null
