package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Lowercase: ImageVector
    get() {
        if (_Lowercase != null) {
            return _Lowercase!!
        }
        _Lowercase = ImageVector.Builder(
            name = "Lowercase",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(334f, 720f)
                quadTo(283f, 720f, 250.5f, 694f)
                quadTo(218f, 668f, 218f, 624f)
                quadTo(218f, 577f, 253.5f, 548.5f)
                quadTo(289f, 520f, 346f, 520f)
                quadTo(372f, 520f, 394.5f, 524.5f)
                quadTo(417f, 529f, 433f, 537f)
                lineTo(433f, 519f)
                quadTo(433f, 481f, 412.5f, 460.5f)
                quadTo(392f, 440f, 353f, 440f)
                quadTo(330f, 440f, 310f, 448f)
                quadTo(290f, 456f, 273f, 473f)
                lineTo(242f, 445f)
                quadTo(266f, 422f, 292f, 411f)
                quadTo(318f, 400f, 353f, 400f)
                quadTo(415f, 400f, 446.5f, 431f)
                quadTo(478f, 462f, 478f, 524f)
                lineTo(478f, 710f)
                lineTo(434f, 710f)
                lineTo(434f, 668f)
                lineTo(430f, 668f)
                quadTo(414f, 694f, 386.5f, 707f)
                quadTo(359f, 720f, 334f, 720f)
                close()
                moveTo(334f, 682f)
                quadTo(370f, 682f, 402f, 652f)
                quadTo(434f, 622f, 434f, 576f)
                quadTo(418f, 568f, 396f, 563f)
                quadTo(374f, 558f, 353f, 558f)
                quadTo(311f, 558f, 287.5f, 575.5f)
                quadTo(264f, 593f, 264f, 624f)
                quadTo(264f, 650f, 284.5f, 666f)
                quadTo(305f, 682f, 334f, 682f)
                close()
                moveTo(704f, 720f)
                lineTo(558f, 574f)
                lineTo(600f, 532f)
                lineTo(674f, 606f)
                lineTo(674f, 320f)
                lineTo(734f, 320f)
                lineTo(734f, 606f)
                lineTo(808f, 532f)
                lineTo(850f, 574f)
                lineTo(704f, 720f)
                close()
            }
        }.build()
        return _Lowercase!!
    }

@Suppress("ObjectPropertyName")
private var _Lowercase: ImageVector? = null
