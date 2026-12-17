package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TurnSharpLeft: ImageVector
    get() {
        if (_TurnSharpLeft != null) {
            return _TurnSharpLeft!!
        }
        _TurnSharpLeft = ImageVector.Builder(
            name = "TurnSharpLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(650f, 810f)
                lineTo(650f, 590f)
                lineTo(310f, 590f)
                quadTo(285.25f, 590f, 267.63f, 572.37f)
                quadTo(250f, 554.75f, 250f, 530f)
                lineTo(250f, 234f)
                lineTo(181f, 303f)
                quadTo(172f, 312f, 160f, 312f)
                quadTo(148f, 312f, 139f, 303f)
                quadTo(130f, 294f, 130f, 282f)
                quadTo(130f, 270f, 139f, 261f)
                lineTo(259f, 141f)
                quadTo(268f, 132f, 280f, 132f)
                quadTo(292f, 132f, 301f, 141f)
                lineTo(421f, 261f)
                quadTo(430f, 270f, 430f, 282f)
                quadTo(430f, 294f, 421f, 303f)
                quadTo(412f, 312f, 400f, 312f)
                quadTo(388f, 312f, 379f, 303f)
                lineTo(310f, 234f)
                lineTo(310f, 530f)
                lineTo(650f, 530f)
                quadTo(674.75f, 530f, 692.38f, 547.62f)
                quadTo(710f, 565.25f, 710f, 590f)
                lineTo(710f, 810f)
                quadTo(710f, 822.75f, 701.32f, 831.37f)
                quadTo(692.65f, 840f, 679.82f, 840f)
                quadTo(667f, 840f, 658.5f, 831.37f)
                quadTo(650f, 822.75f, 650f, 810f)
                close()
            }
        }.build()
        return _TurnSharpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _TurnSharpLeft: ImageVector? = null
