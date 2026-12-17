package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GridGoldenratio: ImageVector
    get() {
        if (_GridGoldenratio != null) {
            return _GridGoldenratio!!
        }
        _GridGoldenratio = ImageVector.Builder(
            name = "GridGoldenratio",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(377f, 880f)
                lineTo(377f, 583f)
                lineTo(80f, 583f)
                lineTo(80f, 523f)
                lineTo(377f, 523f)
                lineTo(377f, 436f)
                lineTo(80f, 436f)
                lineTo(80f, 376f)
                lineTo(377f, 376f)
                lineTo(377f, 80f)
                lineTo(437f, 80f)
                lineTo(437f, 376f)
                lineTo(524f, 376f)
                lineTo(524f, 80f)
                lineTo(584f, 80f)
                lineTo(584f, 376f)
                lineTo(880f, 376f)
                lineTo(880f, 436f)
                lineTo(584f, 436f)
                lineTo(584f, 523f)
                lineTo(880f, 523f)
                lineTo(880f, 583f)
                lineTo(584f, 583f)
                lineTo(584f, 880f)
                lineTo(524f, 880f)
                lineTo(524f, 583f)
                lineTo(437f, 583f)
                lineTo(437f, 880f)
                lineTo(377f, 880f)
                close()
                moveTo(437f, 523f)
                lineTo(524f, 523f)
                lineTo(524f, 436f)
                lineTo(437f, 436f)
                lineTo(437f, 523f)
                close()
            }
        }.build()
        return _GridGoldenratio!!
    }

@Suppress("ObjectPropertyName")
private var _GridGoldenratio: ImageVector? = null
