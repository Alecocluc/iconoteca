package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ThingsToDo: ImageVector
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
                moveTo(80f, 840f)
                lineTo(80f, 780f)
                lineTo(242f, 780f)
                lineTo(242f, 588f)
                lineTo(152f, 588f)
                lineTo(152f, 528f)
                lineTo(243f, 528f)
                quadTo(248f, 444f, 304f, 389f)
                quadTo(360f, 334f, 450f, 324f)
                lineTo(450f, 120f)
                lineTo(718f, 120f)
                lineTo(718f, 266f)
                lineTo(510f, 266f)
                lineTo(510f, 324f)
                quadTo(600f, 334f, 656f, 389f)
                quadTo(712f, 444f, 717f, 528f)
                lineTo(808f, 528f)
                lineTo(808f, 588f)
                lineTo(718f, 588f)
                lineTo(718f, 780f)
                lineTo(880f, 780f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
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
