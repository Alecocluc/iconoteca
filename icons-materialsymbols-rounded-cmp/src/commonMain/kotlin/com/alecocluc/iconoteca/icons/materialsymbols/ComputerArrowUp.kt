package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ComputerArrowUp: ImageVector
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
                quadTo(450f, 573.75f, 458.68f, 582.37f)
                quadTo(467.35f, 591f, 480.18f, 591f)
                quadTo(493f, 591f, 501.5f, 582.37f)
                quadTo(510f, 573.75f, 510f, 561f)
                lineTo(510f, 364f)
                lineTo(563f, 417f)
                quadTo(572f, 426f, 584f, 426f)
                quadTo(596f, 426f, 605f, 417f)
                quadTo(614f, 408f, 614f, 396f)
                quadTo(614f, 384f, 605f, 375f)
                lineTo(480f, 250f)
                lineTo(355f, 375f)
                quadTo(346f, 383.73f, 346f, 395.36f)
                quadTo(346f, 407f, 354.84f, 416f)
                quadTo(363.68f, 425f, 375.84f, 425f)
                quadTo(388f, 425f, 397f, 416f)
                lineTo(450f, 363f)
                close()
                moveTo(70f, 840f)
                quadTo(57.25f, 840f, 48.63f, 831.32f)
                quadTo(40f, 822.65f, 40f, 809.82f)
                quadTo(40f, 797f, 48.63f, 788.5f)
                quadTo(57.25f, 780f, 70f, 780f)
                lineTo(890f, 780f)
                quadTo(902.75f, 780f, 911.38f, 788.68f)
                quadTo(920f, 797.35f, 920f, 810.18f)
                quadTo(920f, 823f, 911.38f, 831.5f)
                quadTo(902.75f, 840f, 890f, 840f)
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
                moveTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _ComputerArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _ComputerArrowUp: ImageVector? = null
