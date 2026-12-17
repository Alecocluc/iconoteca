package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Gradient: ImageVector
    get() {
        if (_Gradient != null) {
            return _Gradient!!
        }
        _Gradient = ImageVector.Builder(
            name = "Gradient",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(437f, 436f)
                lineTo(437f, 522f)
                lineTo(522f, 522f)
                lineTo(522f, 436f)
                lineTo(437f, 436f)
                close()
                moveTo(266f, 436f)
                lineTo(266f, 522f)
                lineTo(351f, 522f)
                lineTo(351f, 436f)
                lineTo(266f, 436f)
                close()
                moveTo(351f, 522f)
                lineTo(351f, 608f)
                lineTo(437f, 608f)
                lineTo(437f, 522f)
                lineTo(351f, 522f)
                close()
                moveTo(522f, 522f)
                lineTo(522f, 608f)
                lineTo(608f, 608f)
                lineTo(608f, 522f)
                lineTo(522f, 522f)
                close()
                moveTo(180f, 522f)
                lineTo(180f, 608f)
                lineTo(266f, 608f)
                lineTo(266f, 522f)
                lineTo(180f, 522f)
                close()
                moveTo(608f, 436f)
                lineTo(608f, 522f)
                lineTo(694f, 522f)
                lineTo(694f, 608f)
                lineTo(780f, 608f)
                lineTo(780f, 522f)
                lineTo(694f, 522f)
                lineTo(694f, 436f)
                lineTo(608f, 436f)
                close()
                moveTo(265.5f, 608f)
                lineTo(265.5f, 694f)
                lineTo(180f, 694f)
                lineTo(180f, 780f)
                lineTo(265.5f, 780f)
                lineTo(265.5f, 694f)
                lineTo(351f, 694f)
                lineTo(351f, 780f)
                lineTo(436.75f, 780f)
                lineTo(436.75f, 694f)
                lineTo(522.5f, 694f)
                lineTo(522.5f, 780f)
                lineTo(608.25f, 780f)
                lineTo(608.25f, 694f)
                lineTo(694f, 694f)
                lineTo(694f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 694f)
                lineTo(694f, 694f)
                lineTo(694f, 608f)
                lineTo(608f, 608f)
                lineTo(608f, 694f)
                lineTo(522f, 694f)
                lineTo(522f, 608f)
                lineTo(436.5f, 608f)
                lineTo(436.5f, 694f)
                lineTo(351f, 694f)
                lineTo(351f, 608f)
                lineTo(265.5f, 608f)
                close()
                moveTo(780f, 436f)
                lineTo(780f, 522f)
                lineTo(780f, 436f)
                close()
                moveTo(780f, 608f)
                lineTo(780f, 694f)
                lineTo(780f, 608f)
                close()
            }
        }.build()
        return _Gradient!!
    }

@Suppress("ObjectPropertyName")
private var _Gradient: ImageVector? = null
