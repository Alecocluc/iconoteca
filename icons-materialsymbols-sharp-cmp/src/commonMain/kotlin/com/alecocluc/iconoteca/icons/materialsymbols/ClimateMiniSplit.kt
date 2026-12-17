package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ClimateMiniSplit: ImageVector
    get() {
        if (_ClimateMiniSplit != null) {
            return _ClimateMiniSplit!!
        }
        _ClimateMiniSplit = ImageVector.Builder(
            name = "ClimateMiniSplit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 480f)
                lineTo(80f, 480f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 480f)
                close()
                moveTo(170f, 759f)
                lineTo(170f, 699f)
                quadTo(220f, 699f, 255f, 664.29f)
                quadTo(290f, 629.58f, 290f, 580f)
                lineTo(350f, 580f)
                quadTo(350f, 655f, 297.35f, 707f)
                quadTo(244.7f, 759f, 170f, 759f)
                close()
                moveTo(790f, 759f)
                quadTo(715f, 759f, 663f, 707f)
                quadTo(611f, 655f, 611f, 580f)
                lineTo(671f, 580f)
                quadTo(671f, 630f, 705.71f, 664.5f)
                quadTo(740.42f, 699f, 790f, 699f)
                lineTo(790f, 759f)
                close()
                moveTo(450f, 800f)
                lineTo(450f, 580f)
                lineTo(510f, 580f)
                lineTo(510f, 800f)
                lineTo(450f, 800f)
                close()
                moveTo(820f, 420f)
                lineTo(140f, 420f)
                lineTo(820f, 420f)
                close()
                moveTo(250f, 420f)
                lineTo(250f, 250f)
                lineTo(710f, 250f)
                lineTo(710f, 420f)
                lineTo(650f, 420f)
                lineTo(650f, 310f)
                lineTo(310f, 310f)
                lineTo(310f, 420f)
                lineTo(250f, 420f)
                close()
                moveTo(140f, 420f)
                lineTo(820f, 420f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 420f)
                close()
            }
        }.build()
        return _ClimateMiniSplit!!
    }

@Suppress("ObjectPropertyName")
private var _ClimateMiniSplit: ImageVector? = null
