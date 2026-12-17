package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ThingsToDo: ImageVector
    get() {
        if (_ThingsToDo != null) {
            return _ThingsToDo!!
        }
        _ThingsToDo = ImageVector.Builder(
            name = "ThingsToDo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242f, 780f)
                lineTo(242f, 588f)
                lineTo(182f, 588f)
                quadTo(169.25f, 588f, 160.63f, 579.32f)
                quadTo(152f, 570.65f, 152f, 557.82f)
                quadTo(152f, 545f, 160.63f, 536.5f)
                quadTo(169.25f, 528f, 182f, 528f)
                lineTo(243f, 528f)
                quadTo(248f, 444f, 304f, 389f)
                quadTo(360f, 334f, 450f, 324f)
                lineTo(450f, 150f)
                quadTo(450f, 137.25f, 458.63f, 128.62f)
                quadTo(467.25f, 120f, 480f, 120f)
                lineTo(688f, 120f)
                quadTo(700.75f, 120f, 709.38f, 128.62f)
                quadTo(718f, 137.25f, 718f, 150f)
                lineTo(718f, 236f)
                quadTo(718f, 248.75f, 709.38f, 257.37f)
                quadTo(700.75f, 266f, 688f, 266f)
                lineTo(510f, 266f)
                lineTo(510f, 324f)
                quadTo(600f, 334f, 656f, 389f)
                quadTo(712f, 444f, 717f, 528f)
                lineTo(778f, 528f)
                quadTo(790.75f, 528f, 799.38f, 536.68f)
                quadTo(808f, 545.35f, 808f, 558.18f)
                quadTo(808f, 571f, 799.38f, 579.5f)
                quadTo(790.75f, 588f, 778f, 588f)
                lineTo(718f, 588f)
                lineTo(718f, 780f)
                lineTo(850f, 780f)
                quadTo(862.75f, 780f, 871.38f, 788.68f)
                quadTo(880f, 797.35f, 880f, 810.18f)
                quadTo(880f, 823f, 871.38f, 831.5f)
                quadTo(862.75f, 840f, 850f, 840f)
                lineTo(110f, 840f)
                quadTo(97.25f, 840f, 88.63f, 831.32f)
                quadTo(80f, 822.65f, 80f, 809.82f)
                quadTo(80f, 797f, 88.63f, 788.5f)
                quadTo(97.25f, 780f, 110f, 780f)
                lineTo(242f, 780f)
                close()
                moveTo(302f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 588f)
                lineTo(302f, 588f)
                lineTo(302f, 780f)
                close()
                moveTo(510f, 780f)
                lineTo(658f, 780f)
                lineTo(658f, 588f)
                lineTo(510f, 588f)
                lineTo(510f, 780f)
                close()
                moveTo(305f, 528f)
                lineTo(655f, 528f)
                quadTo(650f, 464f, 601f, 423f)
                quadTo(552f, 382f, 480f, 382f)
                quadTo(408f, 382f, 359f, 423f)
                quadTo(310f, 464f, 305f, 528f)
                close()
                moveTo(480f, 528f)
                close()
            }
        }.build()
        return _ThingsToDo!!
    }

@Suppress("ObjectPropertyName")
private var _ThingsToDo: ImageVector? = null
