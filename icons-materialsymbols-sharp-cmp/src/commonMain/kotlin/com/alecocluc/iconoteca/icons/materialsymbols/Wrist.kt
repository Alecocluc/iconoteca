package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Wrist: ImageVector
    get() {
        if (_Wrist != null) {
            return _Wrist!!
        }
        _Wrist = ImageVector.Builder(
            name = "Wrist",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 872f)
                lineTo(248f, 680f)
                lineTo(40f, 680f)
                lineTo(40f, 620f)
                lineTo(272f, 620f)
                lineTo(440f, 787f)
                lineTo(369f, 640f)
                lineTo(840f, 640f)
                lineTo(840f, 700f)
                lineTo(465f, 700f)
                lineTo(513f, 799f)
                lineTo(440f, 872f)
                close()
                moveTo(40f, 340f)
                lineTo(40f, 280f)
                lineTo(227.51f, 280f)
                lineTo(307f, 200f)
                lineTo(800f, 200f)
                lineTo(800f, 260f)
                lineTo(333f, 260f)
                lineTo(252f, 340f)
                lineTo(40f, 340f)
                close()
                moveTo(570f, 555f)
                lineTo(570f, 495f)
                lineTo(920f, 495f)
                lineTo(920f, 555f)
                lineTo(570f, 555f)
                close()
                moveTo(570f, 405f)
                lineTo(570f, 345f)
                lineTo(880f, 345f)
                lineTo(880f, 405f)
                lineTo(570f, 405f)
                close()
                moveTo(40f, 523f)
                close()
            }
        }.build()
        return _Wrist!!
    }

@Suppress("ObjectPropertyName")
private var _Wrist: ImageVector? = null
