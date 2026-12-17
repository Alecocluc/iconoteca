package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BrowseActivity: ImageVector
    get() {
        if (_BrowseActivity != null) {
            return _BrowseActivity!!
        }
        _BrowseActivity = ImageVector.Builder(
            name = "BrowseActivity",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(70f, 840f)
                quadTo(57f, 840f, 48.5f, 831.5f)
                quadTo(40f, 823f, 40f, 810f)
                quadTo(40f, 797f, 48.5f, 788.5f)
                quadTo(57f, 780f, 70f, 780f)
                lineTo(890f, 780f)
                quadTo(903f, 780f, 911.5f, 788.5f)
                quadTo(920f, 797f, 920f, 810f)
                quadTo(920f, 823f, 911.5f, 831.5f)
                quadTo(903f, 840f, 890f, 840f)
                lineTo(70f, 840f)
                close()
                moveTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 430f)
                lineTo(301f, 430f)
                lineTo(373f, 574f)
                quadTo(377f, 582f, 384.5f, 586f)
                quadTo(392f, 590f, 400f, 590f)
                quadTo(408f, 590f, 415.5f, 586f)
                quadTo(423f, 582f, 427f, 574f)
                lineTo(558f, 345f)
                lineTo(592f, 414f)
                quadTo(596f, 422f, 603.5f, 426f)
                quadTo(611f, 430f, 619f, 430f)
                lineTo(880f, 430f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(140f, 720f)
                close()
                moveTo(402f, 498f)
                lineTo(347f, 386f)
                quadTo(343f, 378f, 335.5f, 374f)
                quadTo(328f, 370f, 320f, 370f)
                lineTo(80f, 370f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 370f)
                lineTo(638f, 370f)
                lineTo(587f, 267f)
                quadTo(583f, 259f, 575.5f, 255.5f)
                quadTo(568f, 252f, 560f, 252f)
                quadTo(552f, 252f, 544.5f, 255.5f)
                quadTo(537f, 259f, 533f, 267f)
                lineTo(402f, 498f)
                close()
            }
        }.build()
        return _BrowseActivity!!
    }

@Suppress("ObjectPropertyName")
private var _BrowseActivity: ImageVector? = null
