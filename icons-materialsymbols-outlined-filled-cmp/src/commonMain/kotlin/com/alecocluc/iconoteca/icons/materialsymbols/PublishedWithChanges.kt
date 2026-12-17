package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PublishedWithChanges: ImageVector
    get() {
        if (_PublishedWithChanges != null) {
            return _PublishedWithChanges!!
        }
        _PublishedWithChanges = ImageVector.Builder(
            name = "PublishedWithChanges",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(430f, 878f)
                quadTo(358f, 869f, 295.5f, 835f)
                quadTo(233f, 801f, 187.5f, 748.5f)
                quadTo(142f, 696f, 116f, 627.5f)
                quadTo(90f, 559f, 90f, 480f)
                quadTo(90f, 392f, 131.5f, 312f)
                quadTo(173f, 232f, 243f, 170f)
                lineTo(121f, 170f)
                lineTo(121f, 110f)
                lineTo(350f, 110f)
                lineTo(350f, 339f)
                lineTo(290f, 339f)
                lineTo(290f, 210f)
                quadTo(226f, 261f, 188f, 331.5f)
                quadTo(150f, 402f, 150f, 480f)
                quadTo(150f, 612f, 230f, 705.5f)
                quadTo(310f, 799f, 430f, 817f)
                lineTo(430f, 878f)
                close()
                moveTo(423f, 650f)
                lineTo(268f, 495f)
                lineTo(310f, 453f)
                lineTo(423f, 566f)
                lineTo(650f, 339f)
                lineTo(692f, 381f)
                lineTo(423f, 650f)
                close()
                moveTo(610f, 850f)
                lineTo(610f, 621f)
                lineTo(670f, 621f)
                lineTo(670f, 750f)
                quadTo(734f, 698f, 772f, 628f)
                quadTo(810f, 558f, 810f, 480f)
                quadTo(810f, 348f, 730f, 254.5f)
                quadTo(650f, 161f, 530f, 143f)
                lineTo(530f, 82f)
                quadTo(676f, 100f, 773f, 211f)
                quadTo(870f, 322f, 870f, 480f)
                quadTo(870f, 568f, 828.5f, 648f)
                quadTo(787f, 728f, 717f, 790f)
                lineTo(839f, 790f)
                lineTo(839f, 850f)
                lineTo(610f, 850f)
                close()
            }
        }.build()
        return _PublishedWithChanges!!
    }

@Suppress("ObjectPropertyName")
private var _PublishedWithChanges: ImageVector? = null
