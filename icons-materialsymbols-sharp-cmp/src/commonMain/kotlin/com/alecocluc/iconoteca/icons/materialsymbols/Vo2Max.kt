package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Vo2Max: ImageVector
    get() {
        if (_Vo2Max != null) {
            return _Vo2Max!!
        }
        _Vo2Max = ImageVector.Builder(
            name = "Vo2Max",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 800f)
                lineTo(40f, 385f)
                lineTo(324f, 158f)
                lineTo(324f, 41f)
                lineTo(384f, 41f)
                lineTo(384f, 158f)
                lineTo(667f, 384f)
                lineTo(667f, 522f)
                lineTo(607f, 522f)
                lineTo(607f, 412f)
                lineTo(464f, 300f)
                lineTo(464f, 800f)
                lineTo(405f, 800f)
                lineTo(405f, 253f)
                lineTo(354f, 210f)
                lineTo(303f, 253f)
                lineTo(303f, 800f)
                lineTo(40f, 800f)
                close()
                moveTo(100f, 740f)
                lineTo(243f, 740f)
                lineTo(243f, 300f)
                lineTo(100f, 413f)
                lineTo(100f, 740f)
                close()
                moveTo(532f, 800f)
                lineTo(532f, 572f)
                lineTo(700f, 572f)
                lineTo(700f, 800f)
                lineTo(532f, 800f)
                close()
                moveTo(580f, 752f)
                lineTo(652f, 752f)
                lineTo(652f, 620f)
                lineTo(580f, 620f)
                lineTo(580f, 752f)
                close()
                moveTo(740f, 880f)
                lineTo(740f, 736f)
                lineTo(872f, 736f)
                lineTo(872f, 688f)
                lineTo(740f, 688f)
                lineTo(740f, 640f)
                lineTo(920f, 640f)
                lineTo(920f, 784f)
                lineTo(788f, 784f)
                lineTo(788f, 832f)
                lineTo(920f, 832f)
                lineTo(920f, 880f)
                lineTo(740f, 880f)
                close()
                moveTo(172f, 520f)
                close()
                moveTo(536f, 520f)
                close()
            }
        }.build()
        return _Vo2Max!!
    }

@Suppress("ObjectPropertyName")
private var _Vo2Max: ImageVector? = null
