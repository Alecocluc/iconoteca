package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.IdCard2: ImageVector
    get() {
        if (_IdCard2 != null) {
            return _IdCard2!!
        }
        _IdCard2 = ImageVector.Builder(
            name = "IdCard2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(298f, 514f)
                lineTo(439f, 373f)
                lineTo(397f, 330f)
                lineTo(297f, 430f)
                lineTo(243f, 376f)
                lineTo(201f, 418f)
                lineTo(298f, 514f)
                close()
                moveTo(220f, 640f)
                lineTo(400f, 640f)
                lineTo(400f, 580f)
                lineTo(220f, 580f)
                lineTo(220f, 640f)
                close()
                moveTo(440f, 640f)
                lineTo(760f, 640f)
                lineTo(760f, 621f)
                quadTo(760f, 579f, 717.5f, 552.5f)
                quadTo(675f, 526f, 600f, 526f)
                quadTo(525f, 526f, 482.5f, 552.5f)
                quadTo(440f, 579f, 440f, 621f)
                lineTo(440f, 640f)
                close()
                moveTo(651.5f, 444.5f)
                quadTo(673f, 423f, 673f, 393f)
                quadTo(673f, 363f, 651.5f, 341.5f)
                quadTo(630f, 320f, 600f, 320f)
                quadTo(570f, 320f, 548.5f, 341.5f)
                quadTo(527f, 363f, 527f, 393f)
                quadTo(527f, 423f, 548.5f, 444.5f)
                quadTo(570f, 466f, 600f, 466f)
                quadTo(630f, 466f, 651.5f, 444.5f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
            }
        }.build()
        return _IdCard2!!
    }

@Suppress("ObjectPropertyName")
private var _IdCard2: ImageVector? = null
