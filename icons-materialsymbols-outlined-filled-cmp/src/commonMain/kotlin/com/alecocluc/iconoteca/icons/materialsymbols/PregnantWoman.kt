package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PregnantWoman: ImageVector
    get() {
        if (_PregnantWoman != null) {
            return _PregnantWoman!!
        }
        _PregnantWoman = ImageVector.Builder(
            name = "PregnantWoman",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(411f, 880f)
                lineTo(411f, 700f)
                lineTo(320f, 700f)
                lineTo(320f, 386f)
                quadTo(320f, 336f, 348f, 308f)
                quadTo(376f, 280f, 426f, 280f)
                quadTo(475f, 280f, 501.5f, 313f)
                quadTo(528f, 346f, 528f, 386f)
                quadTo(580f, 392f, 610f, 427.5f)
                quadTo(640f, 463f, 640f, 517f)
                lineTo(640f, 700f)
                lineTo(485f, 700f)
                lineTo(485f, 880f)
                lineTo(411f, 880f)
                close()
                moveTo(374.5f, 204.5f)
                quadTo(353f, 183f, 353f, 153f)
                quadTo(353f, 123f, 374.5f, 101.5f)
                quadTo(396f, 80f, 426f, 80f)
                quadTo(456f, 80f, 477.5f, 101.5f)
                quadTo(499f, 123f, 499f, 153f)
                quadTo(499f, 183f, 477.5f, 204.5f)
                quadTo(456f, 226f, 426f, 226f)
                quadTo(396f, 226f, 374.5f, 204.5f)
                close()
            }
        }.build()
        return _PregnantWoman!!
    }

@Suppress("ObjectPropertyName")
private var _PregnantWoman: ImageVector? = null
