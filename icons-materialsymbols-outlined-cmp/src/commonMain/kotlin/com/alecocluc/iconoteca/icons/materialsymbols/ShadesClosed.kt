package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShadesClosed: ImageVector
    get() {
        if (_ShadesClosed != null) {
            return _ShadesClosed!!
        }
        _ShadesClosed = ImageVector.Builder(
            name = "ShadesClosed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 880f)
                lineTo(120f, 140f)
                lineTo(80f, 140f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 140f)
                lineTo(840f, 140f)
                lineTo(840f, 880f)
                lineTo(765f, 880f)
                quadTo(750.96f, 840.62f, 717.48f, 815.31f)
                quadTo(684f, 790f, 640.05f, 790f)
                quadTo(595f, 790f, 562f, 815.5f)
                quadTo(529f, 841f, 516f, 880f)
                lineTo(443f, 880f)
                quadTo(430.19f, 840.62f, 397.09f, 815.31f)
                quadTo(364f, 790f, 320.05f, 790f)
                quadTo(275f, 790f, 241.52f, 815.31f)
                quadTo(208.04f, 840.62f, 194f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(180f, 792f)
                quadTo(201f, 770f, 227.5f, 754.5f)
                quadTo(254f, 739f, 285f, 733.75f)
                lineTo(285f, 140f)
                lineTo(180f, 140f)
                lineTo(180f, 792f)
                close()
                moveTo(345f, 732.75f)
                quadTo(376f, 738f, 402.5f, 751f)
                quadTo(429f, 764f, 450f, 784f)
                lineTo(450f, 140f)
                lineTo(345f, 140f)
                lineTo(345f, 732.75f)
                close()
                moveTo(510f, 783f)
                quadTo(531f, 763f, 557.5f, 750f)
                quadTo(584f, 737f, 614f, 733f)
                lineTo(614f, 140f)
                lineTo(510f, 140f)
                lineTo(510f, 783f)
                close()
                moveTo(780f, 793f)
                lineTo(780f, 140f)
                lineTo(674f, 140f)
                lineTo(674f, 734f)
                quadTo(705f, 740f, 732f, 755f)
                quadTo(759f, 770f, 780f, 793f)
                close()
                moveTo(285f, 140f)
                lineTo(180f, 140f)
                lineTo(285f, 140f)
                close()
                moveTo(450f, 140f)
                lineTo(345f, 140f)
                lineTo(450f, 140f)
                close()
                moveTo(614f, 140f)
                lineTo(510f, 140f)
                lineTo(614f, 140f)
                close()
                moveTo(780f, 140f)
                lineTo(674f, 140f)
                lineTo(780f, 140f)
                close()
                moveTo(510f, 140f)
                lineTo(450f, 140f)
                lineTo(510f, 140f)
                close()
            }
        }.build()
        return _ShadesClosed!!
    }

@Suppress("ObjectPropertyName")
private var _ShadesClosed: ImageVector? = null
