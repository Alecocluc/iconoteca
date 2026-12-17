package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Switches: ImageVector
    get() {
        if (_Switches != null) {
            return _Switches!!
        }
        _Switches = ImageVector.Builder(
            name = "Switches",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 671f)
                quadTo(190f, 671f, 135f, 616.5f)
                quadTo(80f, 562f, 80f, 481f)
                quadTo(80f, 400f, 134.5f, 345.5f)
                quadTo(189f, 291f, 270f, 291f)
                quadTo(321f, 291f, 360f, 313f)
                quadTo(399f, 335f, 425f, 376f)
                lineTo(775f, 376f)
                quadTo(819f, 376f, 849.5f, 406.5f)
                quadTo(880f, 437f, 880f, 481f)
                quadTo(880f, 525f, 849.5f, 555.5f)
                quadTo(819f, 586f, 775f, 586f)
                lineTo(425f, 586f)
                quadTo(399f, 627f, 360f, 649f)
                quadTo(321f, 671f, 270f, 671f)
                close()
                moveTo(273f, 481f)
                close()
                moveTo(453f, 526f)
                lineTo(775f, 526f)
                quadTo(795f, 526f, 807.5f, 513.5f)
                quadTo(820f, 501f, 820f, 481f)
                quadTo(820f, 461f, 807.5f, 448.5f)
                quadTo(795f, 436f, 775f, 436f)
                lineTo(453f, 436f)
                quadTo(457f, 446f, 458.5f, 458f)
                quadTo(460f, 470f, 460f, 481f)
                quadTo(460f, 492f, 458.5f, 504f)
                quadTo(457f, 516f, 453f, 526f)
                close()
                moveTo(362.5f, 573.5f)
                quadTo(400f, 536f, 400f, 481f)
                quadTo(400f, 426f, 362.5f, 388.5f)
                quadTo(325f, 351f, 270f, 351f)
                quadTo(215f, 351f, 177.5f, 388.5f)
                quadTo(140f, 426f, 140f, 481f)
                quadTo(140f, 536f, 177.5f, 573.5f)
                quadTo(215f, 611f, 270f, 611f)
                quadTo(325f, 611f, 362.5f, 573.5f)
                close()
            }
        }.build()
        return _Switches!!
    }

@Suppress("ObjectPropertyName")
private var _Switches: ImageVector? = null
