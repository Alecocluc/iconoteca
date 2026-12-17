package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ClimateMiniSplit: ImageVector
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
                moveTo(820f, 480f)
                lineTo(140f, 480f)
                quadTo(115.25f, 480f, 97.63f, 462.37f)
                quadTo(80f, 444.75f, 80f, 420f)
                lineTo(80f, 140f)
                quadTo(80f, 115.25f, 97.63f, 97.62f)
                quadTo(115.25f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844.75f, 80f, 862.38f, 97.62f)
                quadTo(880f, 115.25f, 880f, 140f)
                lineTo(880f, 420f)
                quadTo(880f, 444.75f, 862.38f, 462.37f)
                quadTo(844.75f, 480f, 820f, 480f)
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
                lineTo(250f, 310f)
                quadTo(250f, 285.25f, 267.63f, 267.62f)
                quadTo(285.25f, 250f, 310f, 250f)
                lineTo(650f, 250f)
                quadTo(674.75f, 250f, 692.38f, 267.62f)
                quadTo(710f, 285.25f, 710f, 310f)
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
