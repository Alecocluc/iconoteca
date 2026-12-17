package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BoxAdd: ImageVector
    get() {
        if (_BoxAdd != null) {
            return _BoxAdd!!
        }
        _BoxAdd = ImageVector.Builder(
            name = "BoxAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 286f)
                lineTo(780f, 286f)
                lineTo(640f, 286f)
                close()
                moveTo(180f, 286f)
                lineTo(570f, 286f)
                lineTo(548f, 286f)
                lineTo(569f, 286f)
                lineTo(180f, 286f)
                close()
                moveTo(197f, 226f)
                lineTo(762f, 226f)
                lineTo(725.59f, 180f)
                lineTo(233f, 180f)
                lineTo(197f, 226f)
                close()
                moveTo(380f, 531f)
                lineTo(480f, 481f)
                lineTo(580f, 531f)
                lineTo(580f, 286f)
                lineTo(380f, 286f)
                lineTo(380f, 531f)
                close()
                moveTo(612f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 231f)
                lineTo(202f, 120f)
                lineTo(757f, 120f)
                lineTo(840f, 231f)
                lineTo(840f, 486f)
                quadTo(826f, 481f, 811f, 477.5f)
                quadTo(796f, 474f, 780f, 472f)
                lineTo(780f, 286f)
                lineTo(640f, 286f)
                lineTo(640f, 510f)
                quadTo(617f, 526f, 599.5f, 547f)
                quadTo(582f, 568f, 570f, 593f)
                lineTo(480f, 548f)
                lineTo(320f, 628f)
                lineTo(320f, 286f)
                lineTo(180f, 286f)
                lineTo(180f, 780f)
                lineTo(569f, 780f)
                quadTo(577f, 797f, 587.5f, 812.09f)
                quadTo(598f, 827.18f, 612f, 840f)
                close()
                moveTo(732f, 837f)
                lineTo(732f, 717f)
                lineTo(612f, 717f)
                lineTo(612f, 657f)
                lineTo(732f, 657f)
                lineTo(732f, 537f)
                lineTo(792f, 537f)
                lineTo(792f, 657f)
                lineTo(912f, 657f)
                lineTo(912f, 717f)
                lineTo(792f, 717f)
                lineTo(792f, 837f)
                lineTo(732f, 837f)
                close()
            }
        }.build()
        return _BoxAdd!!
    }

@Suppress("ObjectPropertyName")
private var _BoxAdd: ImageVector? = null
