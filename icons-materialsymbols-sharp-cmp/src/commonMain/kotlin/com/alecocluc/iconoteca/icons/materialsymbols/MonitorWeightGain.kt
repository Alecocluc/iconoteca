package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MonitorWeightGain: ImageVector
    get() {
        if (_MonitorWeightGain != null) {
            return _MonitorWeightGain!!
        }
        _MonitorWeightGain = ImageVector.Builder(
            name = "MonitorWeightGain",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(730f, 920f)
                lineTo(730f, 790f)
                lineTo(600f, 790f)
                lineTo(600f, 730f)
                lineTo(730f, 730f)
                lineTo(730f, 600f)
                lineTo(790f, 600f)
                lineTo(790f, 730f)
                lineTo(920f, 730f)
                lineTo(920f, 790f)
                lineTo(790f, 790f)
                lineTo(790f, 920f)
                lineTo(730f, 920f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 541f)
                lineTo(780f, 541f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(541f, 780f)
                lineTo(541f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(563.5f, 436.62f)
                quadTo(598f, 402.24f, 598f, 353.12f)
                quadTo(598f, 304f, 563.62f, 269.5f)
                quadTo(529.24f, 235f, 480.12f, 235f)
                quadTo(431f, 235f, 396.5f, 269.38f)
                quadTo(362f, 303.76f, 362f, 352.88f)
                quadTo(362f, 402f, 396.38f, 436.5f)
                quadTo(430.76f, 471f, 479.88f, 471f)
                quadTo(529f, 471f, 563.5f, 436.62f)
                close()
                moveTo(397f, 373f)
                lineTo(397f, 333f)
                lineTo(437f, 333f)
                lineTo(437f, 373f)
                lineTo(397f, 373f)
                close()
                moveTo(460f, 373f)
                lineTo(460f, 333f)
                lineTo(500f, 333f)
                lineTo(500f, 373f)
                lineTo(460f, 373f)
                close()
                moveTo(523f, 373f)
                lineTo(523f, 333f)
                lineTo(563f, 333f)
                lineTo(563f, 373f)
                lineTo(523f, 373f)
                close()
            }
        }.build()
        return _MonitorWeightGain!!
    }

@Suppress("ObjectPropertyName")
private var _MonitorWeightGain: ImageVector? = null
