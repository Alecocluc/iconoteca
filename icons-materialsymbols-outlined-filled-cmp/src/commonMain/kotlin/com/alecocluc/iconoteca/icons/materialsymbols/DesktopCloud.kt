package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DesktopCloud: ImageVector
    get() {
        if (_DesktopCloud != null) {
            return _DesktopCloud!!
        }
        _DesktopCloud = ImageVector.Builder(
            name = "DesktopCloud",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 550f)
                lineTo(620f, 550f)
                quadTo(658f, 550f, 684f, 523.5f)
                quadTo(710f, 497f, 710f, 459f)
                quadTo(710f, 421f, 683f, 395f)
                quadTo(656f, 369f, 618f, 369f)
                lineTo(609f, 369f)
                lineTo(608f, 360f)
                quadTo(601f, 312f, 564.5f, 281f)
                quadTo(528f, 250f, 480f, 250f)
                quadTo(442f, 250f, 411f, 270f)
                quadTo(380f, 290f, 363f, 325f)
                lineTo(360f, 330f)
                lineTo(354f, 331f)
                quadTo(310f, 333f, 280f, 364.5f)
                quadTo(250f, 396f, 250f, 440f)
                quadTo(250f, 486f, 282f, 518f)
                quadTo(314f, 550f, 360f, 550f)
                close()
                moveTo(334f, 840f)
                lineTo(334f, 780f)
                lineTo(420f, 780f)
                lineTo(420f, 680f)
                lineTo(140f, 680f)
                quadTo(116f, 680f, 98f, 662f)
                quadTo(80f, 644f, 80f, 620f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 620f)
                quadTo(880f, 644f, 862f, 662f)
                quadTo(844f, 680f, 820f, 680f)
                lineTo(540f, 680f)
                lineTo(540f, 780f)
                lineTo(626f, 780f)
                lineTo(626f, 840f)
                lineTo(334f, 840f)
                close()
            }
        }.build()
        return _DesktopCloud!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopCloud: ImageVector? = null
