package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Recenter: ImageVector
    get() {
        if (_Recenter != null) {
            return _Recenter!!
        }
        _Recenter = ImageVector.Builder(
            name = "Recenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 920f)
                lineTo(450f, 733f)
                lineTo(395f, 788f)
                lineTo(352f, 746f)
                lineTo(480f, 618f)
                lineTo(608f, 746f)
                lineTo(566f, 788f)
                lineTo(510f, 733f)
                lineTo(510f, 920f)
                lineTo(450f, 920f)
                close()
                moveTo(214f, 608f)
                lineTo(172f, 565f)
                lineTo(227f, 510f)
                lineTo(40f, 510f)
                lineTo(40f, 450f)
                lineTo(227f, 450f)
                lineTo(172f, 394f)
                lineTo(214f, 352f)
                lineTo(342f, 480f)
                lineTo(214f, 608f)
                close()
                moveTo(747f, 608f)
                lineTo(619f, 480f)
                lineTo(747f, 352f)
                lineTo(789f, 394f)
                lineTo(734f, 450f)
                lineTo(920f, 450f)
                lineTo(920f, 510f)
                lineTo(734f, 510f)
                lineTo(789f, 565f)
                lineTo(747f, 608f)
                close()
                moveTo(480f, 530f)
                quadTo(459f, 530f, 444.5f, 515.5f)
                quadTo(430f, 501f, 430f, 480f)
                quadTo(430f, 459f, 444.5f, 443.5f)
                quadTo(459f, 428f, 480f, 428f)
                quadTo(502f, 428f, 517f, 443f)
                quadTo(532f, 458f, 532f, 480f)
                quadTo(532f, 501f, 516.5f, 515.5f)
                quadTo(501f, 530f, 480f, 530f)
                close()
                moveTo(480f, 341f)
                lineTo(352f, 213f)
                lineTo(395f, 171f)
                lineTo(450f, 226f)
                lineTo(450f, 40f)
                lineTo(510f, 40f)
                lineTo(510f, 226f)
                lineTo(566f, 171f)
                lineTo(608f, 213f)
                lineTo(480f, 341f)
                close()
            }
        }.build()
        return _Recenter!!
    }

@Suppress("ObjectPropertyName")
private var _Recenter: ImageVector? = null
