package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Gradient: ImageVector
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
                moveTo(437f, 522f)
                lineTo(437f, 436f)
                lineTo(522f, 436f)
                lineTo(522f, 522f)
                lineTo(437f, 522f)
                close()
                moveTo(351f, 608f)
                lineTo(351f, 522f)
                lineTo(437f, 522f)
                lineTo(437f, 608f)
                lineTo(351f, 608f)
                close()
                moveTo(522f, 608f)
                lineTo(522f, 522f)
                lineTo(608f, 522f)
                lineTo(608f, 608f)
                lineTo(522f, 608f)
                close()
                moveTo(608f, 522f)
                lineTo(608f, 436f)
                lineTo(694f, 436f)
                lineTo(694f, 522f)
                lineTo(608f, 522f)
                close()
                moveTo(266f, 522f)
                lineTo(266f, 436f)
                lineTo(351f, 436f)
                lineTo(351f, 522f)
                lineTo(266f, 522f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(266f, 780f)
                lineTo(351f, 780f)
                lineTo(351f, 694f)
                lineTo(266f, 694f)
                lineTo(266f, 780f)
                close()
                moveTo(437f, 780f)
                lineTo(522f, 780f)
                lineTo(522f, 694f)
                lineTo(437f, 694f)
                lineTo(437f, 780f)
                close()
                moveTo(780f, 780f)
                lineTo(780f, 694f)
                lineTo(780f, 780f)
                close()
                moveTo(180f, 694f)
                lineTo(266f, 694f)
                lineTo(266f, 608f)
                lineTo(351.33f, 608f)
                lineTo(351.33f, 694f)
                lineTo(436.67f, 694f)
                lineTo(436.67f, 608f)
                lineTo(522f, 608f)
                lineTo(522f, 694f)
                lineTo(608f, 694f)
                lineTo(608f, 608f)
                lineTo(694f, 608f)
                lineTo(694f, 694f)
                lineTo(780f, 694f)
                lineTo(780f, 608f)
                lineTo(694f, 608f)
                lineTo(694f, 522f)
                lineTo(780f, 522f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 522f)
                lineTo(266f, 522f)
                lineTo(266f, 608f)
                lineTo(180f, 608f)
                lineTo(180f, 694f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(780f, 522f)
                lineTo(780f, 608f)
                lineTo(780f, 522f)
                close()
                moveTo(608f, 694f)
                lineTo(608f, 780f)
                lineTo(694f, 780f)
                lineTo(694f, 694f)
                lineTo(608f, 694f)
                close()
            }
        }.build()
        return _Gradient!!
    }

@Suppress("ObjectPropertyName")
private var _Gradient: ImageVector? = null
