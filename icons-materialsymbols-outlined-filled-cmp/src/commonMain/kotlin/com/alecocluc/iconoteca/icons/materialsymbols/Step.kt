package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Step: ImageVector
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
                moveTo(362f, 671f)
                lineTo(320f, 628f)
                lineTo(434f, 512f)
                lineTo(76f, 512f)
                lineTo(76f, 450f)
                lineTo(434f, 450f)
                lineTo(320f, 335f)
                lineTo(362f, 292f)
                lineTo(550f, 481f)
                lineTo(362f, 671f)
                close()
            }
        }.build()
        return _Step!!
    }

@Suppress("ObjectPropertyName")
private var _Step: ImageVector? = null
