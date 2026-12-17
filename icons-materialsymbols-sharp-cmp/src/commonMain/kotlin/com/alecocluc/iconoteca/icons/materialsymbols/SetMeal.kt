package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SetMeal: ImageVector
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
                moveTo(40f, 600f)
                lineTo(40f, 80f)
                lineTo(920f, 80f)
                lineTo(920f, 600f)
                lineTo(40f, 600f)
                close()
                moveTo(100f, 140f)
                lineTo(100f, 540f)
                lineTo(860f, 540f)
                lineTo(860f, 140f)
                lineTo(100f, 140f)
                close()
                moveTo(123f, 740f)
                lineTo(120f, 680f)
                lineTo(839f, 642f)
                lineTo(842f, 702f)
                lineTo(123f, 740f)
                close()
                moveTo(120f, 839f)
                lineTo(120f, 779f)
                lineTo(840f, 779f)
                lineTo(840f, 839f)
                lineTo(120f, 839f)
                close()
                moveTo(420f, 450f)
                quadTo(490.84f, 450f, 556.42f, 425.5f)
                quadTo(622f, 401f, 672f, 350f)
                quadTo(677f, 387f, 709f, 407.5f)
                quadTo(741f, 428f, 780f, 430f)
                lineTo(780f, 250f)
                quadTo(740f, 253f, 707.5f, 273f)
                quadTo(675f, 293f, 671f, 331f)
                quadTo(620.23f, 282.37f, 555.56f, 256.19f)
                quadTo(490.89f, 230f, 420f, 230f)
                quadTo(345.21f, 230f, 276.11f, 255.5f)
                quadTo(207f, 281f, 162f, 340f)
                quadTo(207f, 399f, 276.11f, 424.5f)
                quadTo(345.21f, 450f, 420f, 450f)
                close()
                moveTo(100f, 140f)
                lineTo(100f, 540f)
                lineTo(100f, 140f)
                close()
            }
        }.build()
        return _SetMeal!!
    }

@Suppress("ObjectPropertyName")
private var _SetMeal: ImageVector? = null
