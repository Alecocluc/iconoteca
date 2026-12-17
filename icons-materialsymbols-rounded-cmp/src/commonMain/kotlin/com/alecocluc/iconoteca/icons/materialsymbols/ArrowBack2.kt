package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ArrowBack2: ImageVector
    get() {
        if (_ArrowBack2 != null) {
            return _ArrowBack2!!
        }
        _ArrowBack2 = ImageVector.Builder(
            name = "ArrowBack2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 508f)
                quadTo(233f, 503f, 229.5f, 497f)
                quadTo(226f, 491f, 226f, 483f)
                quadTo(226f, 475f, 229.5f, 469f)
                quadTo(233f, 463f, 240f, 458f)
                lineTo(594f, 232f)
                quadTo(598f, 230f, 602f, 229f)
                quadTo(606f, 228f, 610f, 228f)
                quadTo(622f, 228f, 631f, 236f)
                quadTo(640f, 244f, 640f, 258f)
                lineTo(640f, 708f)
                quadTo(640f, 722f, 631f, 730f)
                quadTo(622f, 738f, 610f, 738f)
                quadTo(606f, 738f, 602f, 737f)
                quadTo(598f, 736f, 594f, 734f)
                lineTo(240f, 508f)
                close()
                moveTo(580f, 483f)
                close()
                moveTo(580f, 654f)
                lineTo(580f, 312f)
                lineTo(311f, 483f)
                lineTo(580f, 654f)
                close()
            }
        }.build()
        return _ArrowBack2!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBack2: ImageVector? = null
