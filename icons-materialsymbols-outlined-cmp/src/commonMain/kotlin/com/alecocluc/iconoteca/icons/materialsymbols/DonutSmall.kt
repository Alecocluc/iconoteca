package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DonutSmall: ImageVector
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
                moveTo(521f, 82f)
                quadTo(664f, 96f, 764.03f, 196.21f)
                quadTo(864.07f, 296.42f, 878f, 439f)
                lineTo(594f, 439f)
                quadTo(586f, 413f, 566.5f, 395f)
                quadTo(547f, 377f, 521f, 369f)
                lineTo(521f, 82f)
                close()
                moveTo(581f, 158f)
                lineTo(581f, 332f)
                quadTo(595f, 341f, 608f, 352.5f)
                quadTo(621f, 364f, 629f, 379f)
                lineTo(802f, 379f)
                quadTo(777f, 299f, 719f, 240.5f)
                quadTo(661f, 182f, 581f, 158f)
                close()
                moveTo(439f, 82f)
                lineTo(439f, 369f)
                quadTo(404f, 383f, 382.5f, 414.19f)
                quadTo(361f, 445.38f, 361f, 483f)
                quadTo(361f, 519.08f, 382.5f, 548.04f)
                quadTo(404f, 577f, 439f, 590.09f)
                lineTo(439f, 878f)
                quadTo(286f, 864f, 183.5f, 751f)
                quadTo(81f, 638f, 81f, 483f)
                quadTo(81f, 328f, 183f, 212.5f)
                quadTo(285f, 97f, 439f, 82f)
                close()
                moveTo(379f, 158f)
                quadTo(270f, 188f, 205.5f, 279f)
                quadTo(141f, 370f, 141f, 483f)
                quadTo(141f, 594f, 207f, 682.5f)
                quadTo(273f, 771f, 379f, 803f)
                lineTo(379f, 629f)
                quadTo(342f, 604f, 321.5f, 566f)
                quadTo(301f, 528f, 301f, 483f)
                quadTo(301f, 438f, 321f, 398f)
                quadTo(341f, 358f, 379f, 332f)
                lineTo(379f, 158f)
                close()
                moveTo(594f, 521f)
                lineTo(878f, 521f)
                quadTo(864f, 664f, 763.79f, 764.03f)
                quadTo(663.58f, 864.07f, 521f, 878f)
                lineTo(521f, 590f)
                quadTo(547f, 582f, 566.5f, 564.5f)
                quadTo(586f, 547f, 594f, 521f)
                close()
                moveTo(629.17f, 581f)
                quadTo(619f, 595f, 607.5f, 608f)
                quadTo(596f, 621f, 581f, 629f)
                lineTo(581f, 802f)
                quadTo(661f, 779f, 719f, 720f)
                quadTo(777f, 661f, 802f, 581f)
                lineTo(629.17f, 581f)
                close()
                moveTo(301f, 481f)
                close()
                moveTo(629f, 379f)
                close()
                moveTo(629f, 581f)
                close()
            }
        }.build()
        return _DonutSmall!!
    }

@Suppress("ObjectPropertyName")
private var _DonutSmall: ImageVector? = null
