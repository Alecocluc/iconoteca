package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AddTriangle: ImageVector
    get() {
        if (_AddTriangle != null) {
            return _AddTriangle!!
        }
        _AddTriangle = ImageVector.Builder(
            name = "AddTriangle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(118f, 800f)
                quadTo(91.62f, 800f, 78.81f, 777.5f)
                quadTo(66f, 755f, 79f, 732f)
                lineTo(441f, 107f)
                quadTo(447.72f, 96f, 458.16f, 90.5f)
                quadTo(468.61f, 85f, 479.81f, 85f)
                quadTo(491f, 85f, 501.59f, 90.5f)
                quadTo(512.19f, 96f, 519f, 107f)
                lineTo(881f, 732f)
                quadTo(894f, 755f, 881.19f, 777.5f)
                quadTo(868.38f, 800f, 842f, 800f)
                lineTo(118f, 800f)
                close()
                moveTo(144f, 740f)
                lineTo(816f, 740f)
                lineTo(480f, 160f)
                lineTo(144f, 740f)
                close()
                moveTo(450f, 577f)
                lineTo(450f, 630f)
                quadTo(450f, 642.75f, 458.68f, 651.37f)
                quadTo(467.35f, 660f, 480.18f, 660f)
                quadTo(493f, 660f, 501.5f, 651.37f)
                quadTo(510f, 642.75f, 510f, 630f)
                lineTo(510f, 577f)
                lineTo(564f, 577f)
                quadTo(576.75f, 577f, 585.38f, 568.32f)
                quadTo(594f, 559.65f, 594f, 546.82f)
                quadTo(594f, 534f, 585.38f, 525.5f)
                quadTo(576.75f, 517f, 564f, 517f)
                lineTo(510f, 517f)
                lineTo(510f, 463f)
                quadTo(510f, 450.25f, 501.32f, 441.62f)
                quadTo(492.65f, 433f, 479.82f, 433f)
                quadTo(467f, 433f, 458.5f, 441.62f)
                quadTo(450f, 450.25f, 450f, 463f)
                lineTo(450f, 517f)
                lineTo(396f, 517f)
                quadTo(383.25f, 517f, 374.63f, 525.68f)
                quadTo(366f, 534.35f, 366f, 547.18f)
                quadTo(366f, 560f, 374.63f, 568.5f)
                quadTo(383.25f, 577f, 396f, 577f)
                lineTo(450f, 577f)
                close()
                moveTo(480f, 547f)
                close()
            }
        }.build()
        return _AddTriangle!!
    }

@Suppress("ObjectPropertyName")
private var _AddTriangle: ImageVector? = null
