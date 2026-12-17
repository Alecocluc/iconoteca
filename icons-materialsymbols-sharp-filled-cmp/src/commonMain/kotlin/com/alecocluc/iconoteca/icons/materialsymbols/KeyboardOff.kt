package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.KeyboardOff: ImageVector
    get() {
        if (_KeyboardOff != null) {
            return _KeyboardOff!!
        }
        _KeyboardOff = ImageVector.Builder(
            name = "KeyboardOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(857f, 904f)
                lineTo(106f, 155f)
                lineTo(149f, 112f)
                lineTo(899f, 862f)
                lineTo(857f, 904f)
                close()
                moveTo(300f, 635f)
                lineTo(672f, 635f)
                lineTo(612f, 575f)
                lineTo(300f, 575f)
                lineTo(300f, 635f)
                close()
                moveTo(203f, 510f)
                lineTo(263f, 510f)
                lineTo(263f, 450f)
                lineTo(203f, 450f)
                lineTo(203f, 510f)
                close()
                moveTo(327f, 510f)
                lineTo(387f, 510f)
                lineTo(387f, 450f)
                lineTo(327f, 450f)
                lineTo(327f, 510f)
                close()
                moveTo(697f, 510f)
                lineTo(757f, 510f)
                lineTo(757f, 450f)
                lineTo(697f, 450f)
                lineTo(697f, 510f)
                close()
                moveTo(203f, 385f)
                lineTo(263f, 385f)
                lineTo(263f, 325f)
                lineTo(203f, 325f)
                lineTo(203f, 385f)
                close()
                moveTo(574f, 385f)
                lineTo(634f, 385f)
                lineTo(634f, 325f)
                lineTo(574f, 325f)
                lineTo(574f, 385f)
                close()
                moveTo(697f, 385f)
                lineTo(757f, 385f)
                lineTo(757f, 325f)
                lineTo(697f, 325f)
                lineTo(697f, 385f)
                close()
                moveTo(80f, 760f)
                lineTo(80f, 200f)
                lineTo(237f, 200f)
                lineTo(797f, 760f)
                lineTo(80f, 760f)
                close()
                moveTo(880f, 758f)
                lineTo(634f, 510f)
                lineTo(634f, 450f)
                lineTo(572f, 450f)
                lineTo(510f, 385f)
                lineTo(510f, 325f)
                lineTo(447f, 325f)
                lineTo(323f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 758f)
                close()
            }
        }.build()
        return _KeyboardOff!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardOff: ImageVector? = null
