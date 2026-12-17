package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Brightness2: ImageVector
    get() {
        if (_Brightness2 != null) {
            return _Brightness2!!
        }
        _Brightness2 = ImageVector.Builder(
            name = "Brightness2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(382f, 80f)
                quadTo(463f, 80f, 534f, 110.5f)
                quadTo(605f, 141f, 658.5f, 194.5f)
                quadTo(712f, 248f, 742.5f, 321f)
                quadTo(773f, 394f, 773f, 479f)
                quadTo(773f, 564f, 742f, 637.5f)
                quadTo(711f, 711f, 658f, 765f)
                quadTo(605f, 819f, 533.5f, 849.5f)
                quadTo(462f, 880f, 381f, 880f)
                quadTo(327f, 880f, 275f, 867f)
                quadTo(223f, 854f, 188f, 834f)
                quadTo(276f, 768f, 324.5f, 676f)
                quadTo(373f, 584f, 373f, 481f)
                quadTo(373f, 377f, 324f, 284f)
                quadTo(275f, 191f, 187f, 127f)
                quadTo(222f, 107f, 274.5f, 93.5f)
                quadTo(327f, 80f, 382f, 80f)
                close()
            }
        }.build()
        return _Brightness2!!
    }

@Suppress("ObjectPropertyName")
private var _Brightness2: ImageVector? = null
