package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TurnSharpRight: ImageVector
    get() {
        if (_TurnSharpRight != null) {
            return _TurnSharpRight!!
        }
        _TurnSharpRight = ImageVector.Builder(
            name = "TurnSharpRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(258.5f, 831.37f)
                quadTo(250f, 822.75f, 250f, 810f)
                lineTo(250f, 590f)
                quadTo(250f, 565.25f, 267.63f, 547.62f)
                quadTo(285.25f, 530f, 310f, 530f)
                lineTo(650f, 530f)
                lineTo(650f, 234f)
                lineTo(581f, 303f)
                quadTo(572f, 312f, 560f, 312f)
                quadTo(548f, 312f, 539f, 303f)
                quadTo(530f, 294f, 530f, 282f)
                quadTo(530f, 270f, 539f, 261f)
                lineTo(659f, 141f)
                quadTo(668f, 132f, 680f, 132f)
                quadTo(692f, 132f, 701f, 141f)
                lineTo(821f, 261f)
                quadTo(830f, 270f, 830f, 282f)
                quadTo(830f, 294f, 821f, 303f)
                quadTo(812f, 312f, 800f, 312f)
                quadTo(788f, 312f, 779f, 303f)
                lineTo(710f, 234f)
                lineTo(710f, 530f)
                quadTo(710f, 554.75f, 692.38f, 572.37f)
                quadTo(674.75f, 590f, 650f, 590f)
                lineTo(310f, 590f)
                lineTo(310f, 810f)
                quadTo(310f, 822.75f, 301.32f, 831.37f)
                quadTo(292.65f, 840f, 279.82f, 840f)
                quadTo(267f, 840f, 258.5f, 831.37f)
                close()
            }
        }.build()
        return _TurnSharpRight!!
    }

@Suppress("ObjectPropertyName")
private var _TurnSharpRight: ImageVector? = null
