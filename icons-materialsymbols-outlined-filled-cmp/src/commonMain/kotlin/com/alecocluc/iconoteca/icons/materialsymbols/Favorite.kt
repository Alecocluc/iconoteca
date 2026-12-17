package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Favorite: ImageVector
    get() {
        if (_Favorite != null) {
            return _Favorite!!
        }
        _Favorite = ImageVector.Builder(
            name = "Favorite",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 839f)
                lineTo(439f, 802f)
                quadTo(333f, 705f, 264f, 634.5f)
                quadTo(195f, 564f, 154f, 508.5f)
                quadTo(113f, 453f, 96.5f, 408f)
                quadTo(80f, 363f, 80f, 317f)
                quadTo(80f, 227f, 140.5f, 166.5f)
                quadTo(201f, 106f, 290f, 106f)
                quadTo(347f, 106f, 395.5f, 133f)
                quadTo(444f, 160f, 480f, 211f)
                quadTo(522f, 157f, 569f, 131.5f)
                quadTo(616f, 106f, 670f, 106f)
                quadTo(759f, 106f, 819.5f, 166.5f)
                quadTo(880f, 227f, 880f, 317f)
                quadTo(880f, 363f, 863.5f, 408f)
                quadTo(847f, 453f, 806f, 508.5f)
                quadTo(765f, 564f, 696f, 634.5f)
                quadTo(627f, 705f, 521f, 802f)
                lineTo(480f, 839f)
                close()
            }
        }.build()
        return _Favorite!!
    }

@Suppress("ObjectPropertyName")
private var _Favorite: ImageVector? = null
