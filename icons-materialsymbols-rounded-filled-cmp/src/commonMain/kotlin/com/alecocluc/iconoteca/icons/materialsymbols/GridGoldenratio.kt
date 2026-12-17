package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.GridGoldenratio: ImageVector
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
                moveTo(377f, 583f)
                lineTo(110f, 583f)
                quadTo(97.25f, 583f, 88.63f, 574.32f)
                quadTo(80f, 565.65f, 80f, 552.82f)
                quadTo(80f, 540f, 88.63f, 531.5f)
                quadTo(97.25f, 523f, 110f, 523f)
                lineTo(377f, 523f)
                lineTo(377f, 436f)
                lineTo(110f, 436f)
                quadTo(97.25f, 436f, 88.63f, 427.32f)
                quadTo(80f, 418.65f, 80f, 405.82f)
                quadTo(80f, 393f, 88.63f, 384.5f)
                quadTo(97.25f, 376f, 110f, 376f)
                lineTo(377f, 376f)
                lineTo(377f, 110f)
                quadTo(377f, 97.25f, 385.68f, 88.62f)
                quadTo(394.35f, 80f, 407.18f, 80f)
                quadTo(420f, 80f, 428.5f, 88.62f)
                quadTo(437f, 97.25f, 437f, 110f)
                lineTo(437f, 376f)
                lineTo(524f, 376f)
                lineTo(524f, 110f)
                quadTo(524f, 97.25f, 532.68f, 88.62f)
                quadTo(541.35f, 80f, 554.18f, 80f)
                quadTo(567f, 80f, 575.5f, 88.62f)
                quadTo(584f, 97.25f, 584f, 110f)
                lineTo(584f, 376f)
                lineTo(850f, 376f)
                quadTo(862.75f, 376f, 871.38f, 384.68f)
                quadTo(880f, 393.35f, 880f, 406.18f)
                quadTo(880f, 419f, 871.38f, 427.5f)
                quadTo(862.75f, 436f, 850f, 436f)
                lineTo(584f, 436f)
                lineTo(584f, 523f)
                lineTo(850f, 523f)
                quadTo(862.75f, 523f, 871.38f, 531.68f)
                quadTo(880f, 540.35f, 880f, 553.18f)
                quadTo(880f, 566f, 871.38f, 574.5f)
                quadTo(862.75f, 583f, 850f, 583f)
                lineTo(584f, 583f)
                lineTo(584f, 850f)
                quadTo(584f, 862.75f, 575.32f, 871.37f)
                quadTo(566.65f, 880f, 553.82f, 880f)
                quadTo(541f, 880f, 532.5f, 871.37f)
                quadTo(524f, 862.75f, 524f, 850f)
                lineTo(524f, 583f)
                lineTo(437f, 583f)
                lineTo(437f, 850f)
                quadTo(437f, 862.75f, 428.32f, 871.37f)
                quadTo(419.65f, 880f, 406.82f, 880f)
                quadTo(394f, 880f, 385.5f, 871.37f)
                quadTo(377f, 862.75f, 377f, 850f)
                lineTo(377f, 583f)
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
