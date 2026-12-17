package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DonutSmall: ImageVector
    get() {
        if (_DonutSmall != null) {
            return _DonutSmall!!
        }
        _DonutSmall = ImageVector.Builder(
            name = "DonutSmall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(594f, 439f)
                quadTo(586f, 413f, 566.5f, 395f)
                quadTo(547f, 377f, 521f, 369f)
                lineTo(521f, 82f)
                quadTo(664f, 96f, 764f, 196f)
                quadTo(864f, 296f, 878f, 439f)
                lineTo(594f, 439f)
                close()
                moveTo(439f, 878f)
                quadTo(286f, 864f, 183.5f, 751f)
                quadTo(81f, 638f, 81f, 483f)
                quadTo(81f, 328f, 183f, 212.5f)
                quadTo(285f, 97f, 439f, 82f)
                lineTo(439f, 369f)
                quadTo(404f, 383f, 382.5f, 414f)
                quadTo(361f, 445f, 361f, 483f)
                quadTo(361f, 519f, 382.5f, 548f)
                quadTo(404f, 577f, 439f, 590f)
                lineTo(439f, 878f)
                close()
                moveTo(521f, 878f)
                lineTo(521f, 590f)
                quadTo(547f, 582f, 566.5f, 564.5f)
                quadTo(586f, 547f, 594f, 521f)
                lineTo(878f, 521f)
                quadTo(864f, 664f, 764f, 764f)
                quadTo(664f, 864f, 521f, 878f)
                close()
            }
        }.build()
        return _DonutSmall!!
    }

@Suppress("ObjectPropertyName")
private var _DonutSmall: ImageVector? = null
