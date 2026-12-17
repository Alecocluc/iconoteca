package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.FrontHand: ImageVector
    get() {
        if (_FrontHand != null) {
            return _FrontHand!!
        }
        _FrontHand = ImageVector.Builder(
            name = "FrontHand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(257.56f, 823f)
                quadTo(160f, 726f, 160f, 586f)
                lineTo(160f, 160f)
                lineTo(220f, 160f)
                lineTo(220f, 450f)
                lineTo(326f, 450f)
                lineTo(326f, 80f)
                lineTo(386f, 80f)
                lineTo(386f, 450f)
                lineTo(493f, 450f)
                lineTo(493f, 40f)
                lineTo(553f, 40f)
                lineTo(553f, 450f)
                lineTo(660f, 450f)
                lineTo(660f, 120f)
                lineTo(720f, 120f)
                lineTo(720f, 426f)
                quadTo(703f, 446f, 691.5f, 469.92f)
                quadTo(680f, 493.84f, 680f, 520f)
                lineTo(680f, 570f)
                lineTo(610f, 570f)
                quadTo(553f, 570f, 516.5f, 615f)
                quadTo(480f, 660f, 480f, 720f)
                lineTo(480f, 750f)
                lineTo(520f, 750f)
                lineTo(520f, 720f)
                quadTo(520f, 677f, 544.5f, 643.5f)
                quadTo(569f, 610f, 610f, 610f)
                lineTo(720f, 610f)
                lineTo(720f, 520f)
                quadTo(720f, 482f, 746f, 456f)
                quadTo(772f, 430f, 810f, 430f)
                lineTo(840f, 430f)
                lineTo(840f, 584f)
                quadTo(832f, 725f, 733.5f, 822.5f)
                quadTo(635f, 920f, 495.06f, 920f)
                quadTo(355.12f, 920f, 257.56f, 823f)
                close()
            }
        }.build()
        return _FrontHand!!
    }

@Suppress("ObjectPropertyName")
private var _FrontHand: ImageVector? = null
