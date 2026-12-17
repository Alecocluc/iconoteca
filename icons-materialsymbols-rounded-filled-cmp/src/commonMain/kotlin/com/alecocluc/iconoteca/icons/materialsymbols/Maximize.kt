package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Maximize: ImageVector
    get() {
        if (_Maximize != null) {
            return _Maximize!!
        }
        _Maximize = ImageVector.Builder(
            name = "Maximize",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 180f)
                quadTo(177.25f, 180f, 168.63f, 171.32f)
                quadTo(160f, 162.65f, 160f, 149.82f)
                quadTo(160f, 137f, 168.63f, 128.5f)
                quadTo(177.25f, 120f, 190f, 120f)
                lineTo(770f, 120f)
                quadTo(782.75f, 120f, 791.38f, 128.68f)
                quadTo(800f, 137.35f, 800f, 150.18f)
                quadTo(800f, 163f, 791.38f, 171.5f)
                quadTo(782.75f, 180f, 770f, 180f)
                lineTo(190f, 180f)
                close()
            }
        }.build()
        return _Maximize!!
    }

@Suppress("ObjectPropertyName")
private var _Maximize: ImageVector? = null
