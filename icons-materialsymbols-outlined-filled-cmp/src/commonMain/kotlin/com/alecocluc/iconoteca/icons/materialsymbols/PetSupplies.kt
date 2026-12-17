package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PetSupplies: ImageVector
    get() {
        if (_PetSupplies != null) {
            return _PetSupplies!!
        }
        _PetSupplies = ImageVector.Builder(
            name = "PetSupplies",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(368f, 880f)
                quadTo(314f, 880f, 278f, 844f)
                quadTo(242f, 808f, 242f, 754f)
                quadTo(242f, 746f, 243.5f, 732.5f)
                quadTo(245f, 719f, 243f, 717f)
                quadTo(241f, 715f, 227.5f, 716.5f)
                quadTo(214f, 718f, 206f, 718f)
                quadTo(152f, 718f, 116f, 682f)
                quadTo(80f, 646f, 80f, 592f)
                quadTo(80f, 538f, 116f, 502f)
                quadTo(152f, 466f, 206f, 466f)
                quadTo(242f, 466f, 267.5f, 479f)
                quadTo(293f, 492f, 306f, 504f)
                lineTo(504f, 306f)
                quadTo(493f, 293f, 479.5f, 267.5f)
                quadTo(466f, 242f, 466f, 206f)
                quadTo(466f, 152f, 502f, 116f)
                quadTo(538f, 80f, 592f, 80f)
                quadTo(646f, 80f, 682f, 116f)
                quadTo(718f, 152f, 718f, 206f)
                quadTo(718f, 214f, 716.5f, 227.5f)
                quadTo(715f, 241f, 717f, 243f)
                quadTo(719f, 245f, 732.5f, 243.5f)
                quadTo(746f, 242f, 754f, 242f)
                quadTo(808f, 242f, 844f, 278f)
                quadTo(880f, 314f, 880f, 368f)
                quadTo(880f, 422f, 844f, 458f)
                quadTo(808f, 494f, 754f, 494f)
                quadTo(718f, 494f, 692.5f, 480.5f)
                quadTo(667f, 467f, 654f, 456f)
                lineTo(456f, 654f)
                quadTo(468f, 667f, 481f, 692.5f)
                quadTo(494f, 718f, 494f, 754f)
                quadTo(494f, 808f, 458f, 844f)
                quadTo(422f, 880f, 368f, 880f)
                close()
            }
        }.build()
        return _PetSupplies!!
    }

@Suppress("ObjectPropertyName")
private var _PetSupplies: ImageVector? = null
