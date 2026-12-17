package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Stat3: ImageVector
    get() {
        if (_Stat3 != null) {
            return _Stat3!!
        }
        _Stat3 = ImageVector.Builder(
            name = "Stat3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(282f, 853f)
                lineTo(240f, 811f)
                lineTo(480f, 571f)
                lineTo(720f, 811f)
                lineTo(678f, 853f)
                lineTo(480f, 655f)
                lineTo(282f, 853f)
                close()
                moveTo(282f, 607f)
                lineTo(240f, 565f)
                lineTo(480f, 325f)
                lineTo(720f, 565f)
                lineTo(678f, 607f)
                lineTo(480f, 409f)
                lineTo(282f, 607f)
                close()
                moveTo(282f, 361f)
                lineTo(240f, 319f)
                lineTo(480f, 79f)
                lineTo(720f, 319f)
                lineTo(678f, 361f)
                lineTo(480f, 163f)
                lineTo(282f, 361f)
                close()
            }
        }.build()
        return _Stat3!!
    }

@Suppress("ObjectPropertyName")
private var _Stat3: ImageVector? = null
