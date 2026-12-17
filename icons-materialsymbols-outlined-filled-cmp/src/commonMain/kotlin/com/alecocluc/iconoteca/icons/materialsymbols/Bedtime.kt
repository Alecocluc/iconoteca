package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Bedtime: ImageVector
    get() {
        if (_Bedtime != null) {
            return _Bedtime!!
        }
        _Bedtime = ImageVector.Builder(
            name = "Bedtime",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(484f, 880f)
                quadTo(400f, 880f, 326.5f, 848f)
                quadTo(253f, 816f, 198.5f, 761.5f)
                quadTo(144f, 707f, 112f, 633.5f)
                quadTo(80f, 560f, 80f, 476f)
                quadTo(80f, 330f, 173f, 218.5f)
                quadTo(266f, 107f, 410f, 80f)
                quadTo(392f, 178f, 421f, 272.5f)
                quadTo(450f, 367f, 521f, 438f)
                quadTo(592f, 509f, 686.5f, 538.5f)
                quadTo(781f, 568f, 880f, 550f)
                quadTo(854f, 694f, 742f, 787f)
                quadTo(630f, 880f, 484f, 880f)
                close()
            }
        }.build()
        return _Bedtime!!
    }

@Suppress("ObjectPropertyName")
private var _Bedtime: ImageVector? = null
