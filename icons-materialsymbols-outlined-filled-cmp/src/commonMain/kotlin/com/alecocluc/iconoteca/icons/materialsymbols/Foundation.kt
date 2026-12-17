package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Foundation: ImageVector
    get() {
        if (_Foundation != null) {
            return _Foundation!!
        }
        _Foundation = ImageVector.Builder(
            name = "Foundation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201f, 840f)
                lineTo(201f, 674f)
                lineTo(118f, 674f)
                lineTo(118f, 614f)
                lineTo(201f, 614f)
                lineTo(201f, 408f)
                lineTo(76f, 503f)
                lineTo(40f, 456f)
                lineTo(480f, 120f)
                lineTo(920f, 456f)
                lineTo(883f, 503f)
                lineTo(758f, 407f)
                lineTo(758f, 614f)
                lineTo(841f, 614f)
                lineTo(841f, 674f)
                lineTo(758f, 674f)
                lineTo(758f, 840f)
                lineTo(698f, 840f)
                lineTo(698f, 674f)
                lineTo(510f, 674f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                lineTo(450f, 674f)
                lineTo(261f, 674f)
                lineTo(261f, 840f)
                lineTo(201f, 840f)
                close()
                moveTo(261f, 614f)
                lineTo(450f, 614f)
                lineTo(450f, 218f)
                lineTo(261f, 362f)
                lineTo(261f, 614f)
                close()
                moveTo(510f, 614f)
                lineTo(698f, 614f)
                lineTo(698f, 362f)
                lineTo(510f, 218f)
                lineTo(510f, 614f)
                close()
            }
        }.build()
        return _Foundation!!
    }

@Suppress("ObjectPropertyName")
private var _Foundation: ImageVector? = null
