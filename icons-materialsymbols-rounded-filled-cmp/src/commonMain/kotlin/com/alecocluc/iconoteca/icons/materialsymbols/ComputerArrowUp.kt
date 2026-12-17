package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ComputerArrowUp: ImageVector
    get() {
        if (_ComputerArrowUp != null) {
            return _ComputerArrowUp!!
        }
        _ComputerArrowUp = ImageVector.Builder(
            name = "ComputerArrowUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 363f)
                lineTo(450f, 561f)
                quadTo(450f, 574f, 458.5f, 582f)
                quadTo(467f, 590f, 480f, 590f)
                quadTo(493f, 590f, 501.5f, 581.5f)
                quadTo(510f, 573f, 510f, 560f)
                lineTo(510f, 363f)
                lineTo(563f, 417f)
                quadTo(572f, 426f, 584f, 425.5f)
                quadTo(596f, 425f, 605f, 416f)
                quadTo(614f, 407f, 614f, 395f)
                quadTo(614f, 383f, 605f, 374f)
                lineTo(480f, 249f)
                lineTo(355f, 375f)
                quadTo(346f, 384f, 346f, 395.5f)
                quadTo(346f, 407f, 355f, 416f)
                quadTo(364f, 425f, 376f, 425f)
                quadTo(388f, 425f, 397f, 416f)
                lineTo(450f, 363f)
                close()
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
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(140f, 720f)
                close()
            }
        }.build()
        return _ComputerArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _ComputerArrowUp: ImageVector? = null
