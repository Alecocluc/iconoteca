package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Layers: ImageVector
    get() {
        if (_Layers != null) {
            return _Layers!!
        }
        _Layers = ImageVector.Builder(
            name = "Layers",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(151f, 574f)
                quadTo(139f, 565.06f, 139.5f, 550.53f)
                quadTo(140f, 536f, 152.08f, 527f)
                quadTo(160.38f, 521f, 170.19f, 521f)
                quadTo(180f, 521f, 188f, 527f)
                lineTo(480f, 754f)
                lineTo(772f, 527f)
                quadTo(780.32f, 521f, 790.16f, 521f)
                quadTo(800f, 521f, 808.25f, 526.97f)
                quadTo(820.25f, 535.92f, 820.63f, 550.46f)
                quadTo(821f, 565f, 809f, 574f)
                lineTo(517f, 801f)
                quadTo(500.5f, 814f, 480.25f, 814f)
                quadTo(460f, 814f, 443f, 801f)
                lineTo(151f, 574f)
                close()
                moveTo(443f, 649f)
                lineTo(181f, 445f)
                quadTo(158f, 427.12f, 158f, 398.06f)
                quadTo(158f, 369f, 181f, 351f)
                lineTo(443f, 147f)
                quadTo(459.5f, 134f, 479.75f, 134f)
                quadTo(500f, 134f, 517f, 147f)
                lineTo(779f, 351f)
                quadTo(802f, 368.88f, 802f, 397.94f)
                quadTo(802f, 427f, 779f, 445f)
                lineTo(517f, 649f)
                quadTo(500.5f, 662f, 480.25f, 662f)
                quadTo(460f, 662f, 443f, 649f)
                close()
                moveTo(480f, 602f)
                lineTo(742f, 398f)
                lineTo(480f, 194f)
                lineTo(218f, 398f)
                lineTo(480f, 602f)
                close()
                moveTo(480f, 398f)
                close()
            }
        }.build()
        return _Layers!!
    }

@Suppress("ObjectPropertyName")
private var _Layers: ImageVector? = null
