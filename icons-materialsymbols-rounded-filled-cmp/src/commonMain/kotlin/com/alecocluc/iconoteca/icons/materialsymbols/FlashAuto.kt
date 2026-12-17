package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FlashAuto: ImageVector
    get() {
        if (_FlashAuto != null) {
            return _FlashAuto!!
        }
        _FlashAuto = ImageVector.Builder(
            name = "FlashAuto",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(666f, 334f)
                lineTo(629f, 429f)
                quadTo(626f, 437f, 619.5f, 441.5f)
                quadTo(613f, 446f, 605f, 446f)
                quadTo(591f, 446f, 583.5f, 434.5f)
                quadTo(576f, 423f, 581f, 410f)
                lineTo(695f, 119f)
                quadTo(701f, 103f, 713.5f, 93f)
                quadTo(726f, 83f, 743f, 82f)
                quadTo(760f, 81f, 773f, 92f)
                quadTo(786f, 103f, 792f, 119f)
                lineTo(906f, 411f)
                quadTo(911f, 424f, 903.5f, 435f)
                quadTo(896f, 446f, 882f, 446f)
                quadTo(874f, 446f, 867.5f, 441.5f)
                quadTo(861f, 437f, 858f, 429f)
                lineTo(821f, 334f)
                lineTo(666f, 334f)
                close()
                moveTo(682f, 287f)
                lineTo(805f, 287f)
                lineTo(751f, 139f)
                lineTo(736f, 139f)
                lineTo(682f, 287f)
                close()
                moveTo(204.5f, 821.5f)
                quadTo(200f, 816f, 200f, 808f)
                lineTo(200f, 560f)
                lineTo(140f, 560f)
                quadTo(115f, 560f, 97.5f, 542.5f)
                quadTo(80f, 525f, 80f, 500f)
                lineTo(80f, 140f)
                quadTo(80f, 115f, 97.5f, 97.5f)
                quadTo(115f, 80f, 140f, 80f)
                lineTo(418f, 80f)
                quadTo(441f, 80f, 456f, 98.5f)
                quadTo(471f, 117f, 464f, 140f)
                lineTo(400f, 360f)
                lineTo(474f, 360f)
                quadTo(501f, 360f, 514f, 384f)
                quadTo(527f, 408f, 511f, 431f)
                lineTo(241f, 821f)
                quadTo(236f, 828f, 229.5f, 829.5f)
                quadTo(223f, 831f, 216f, 829f)
                quadTo(209f, 827f, 204.5f, 821.5f)
                close()
            }
        }.build()
        return _FlashAuto!!
    }

@Suppress("ObjectPropertyName")
private var _FlashAuto: ImageVector? = null
