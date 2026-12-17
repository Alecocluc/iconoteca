package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Keyboard: ImageVector
    get() {
        if (_Keyboard != null) {
            return _Keyboard!!
        }
        _Keyboard = ImageVector.Builder(
            name = "Keyboard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 760f)
                lineTo(80f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 760f)
                lineTo(80f, 760f)
                close()
                moveTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 260f)
                lineTo(140f, 260f)
                lineTo(140f, 700f)
                close()
                moveTo(300f, 635f)
                lineTo(660f, 635f)
                lineTo(660f, 575f)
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
                moveTo(450f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 510f)
                close()
                moveTo(574f, 510f)
                lineTo(634f, 510f)
                lineTo(634f, 450f)
                lineTo(574f, 450f)
                lineTo(574f, 510f)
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
                moveTo(327f, 385f)
                lineTo(387f, 385f)
                lineTo(387f, 325f)
                lineTo(327f, 325f)
                lineTo(327f, 385f)
                close()
                moveTo(450f, 385f)
                lineTo(510f, 385f)
                lineTo(510f, 325f)
                lineTo(450f, 325f)
                lineTo(450f, 385f)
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
                moveTo(140f, 700f)
                lineTo(140f, 260f)
                lineTo(140f, 700f)
                close()
            }
        }.build()
        return _Keyboard!!
    }

@Suppress("ObjectPropertyName")
private var _Keyboard: ImageVector? = null
