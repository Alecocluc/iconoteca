package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Step: ImageVector
    get() {
        if (_Step != null) {
            return _Step!!
        }
        _Step = ImageVector.Builder(
            name = "Step",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(772f, 593f)
                quadTo(725f, 593f, 693f, 560.5f)
                quadTo(661f, 528f, 661f, 481f)
                quadTo(661f, 434f, 693f, 401.5f)
                quadTo(725f, 369f, 772f, 369f)
                quadTo(818f, 369f, 850.5f, 401.5f)
                quadTo(883f, 434f, 883f, 481f)
                quadTo(883f, 528f, 850.5f, 560.5f)
                quadTo(818f, 593f, 772f, 593f)
                close()
                moveTo(434f, 512f)
                lineTo(107f, 512f)
                quadTo(94f, 512f, 85f, 503f)
                quadTo(76f, 494f, 76f, 481f)
                quadTo(76f, 468f, 85f, 459f)
                quadTo(94f, 450f, 107f, 450f)
                lineTo(434f, 450f)
                lineTo(341f, 356f)
                quadTo(332f, 347f, 332f, 335f)
                quadTo(332f, 323f, 341f, 314f)
                quadTo(350f, 305f, 362.5f, 305f)
                quadTo(375f, 305f, 384f, 314f)
                lineTo(529f, 460f)
                quadTo(538f, 469f, 538f, 481f)
                quadTo(538f, 493f, 529f, 502f)
                lineTo(383f, 649f)
                quadTo(374f, 658f, 362f, 658f)
                quadTo(350f, 658f, 341f, 649f)
                quadTo(333f, 640f, 333f, 628f)
                quadTo(333f, 616f, 341f, 607f)
                lineTo(434f, 512f)
                close()
            }
        }.build()
        return _Step!!
    }

@Suppress("ObjectPropertyName")
private var _Step: ImageVector? = null
