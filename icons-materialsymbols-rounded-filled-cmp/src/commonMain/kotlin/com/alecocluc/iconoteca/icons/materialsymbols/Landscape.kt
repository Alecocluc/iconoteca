package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Landscape: ImageVector
    get() {
        if (_Landscape != null) {
            return _Landscape!!
        }
        _Landscape = ImageVector.Builder(
            name = "Landscape",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(76f, 672f)
                lineTo(256f, 432f)
                quadTo(261f, 426f, 267f, 423f)
                quadTo(273f, 420f, 280f, 420f)
                quadTo(287f, 420f, 293f, 423f)
                quadTo(299f, 426f, 304f, 432f)
                lineTo(466f, 648f)
                quadTo(471f, 654f, 477f, 657f)
                quadTo(483f, 660f, 490f, 660f)
                quadTo(509f, 660f, 517f, 643.5f)
                quadTo(525f, 627f, 514f, 612f)
                lineTo(411f, 475f)
                quadTo(405f, 467f, 405f, 457f)
                quadTo(405f, 447f, 411f, 439f)
                lineTo(536f, 272f)
                quadTo(541f, 266f, 547f, 263f)
                quadTo(553f, 260f, 560f, 260f)
                quadTo(567f, 260f, 573f, 263f)
                quadTo(579f, 266f, 584f, 272f)
                lineTo(884f, 672f)
                quadTo(895f, 687f, 887f, 703.5f)
                quadTo(879f, 720f, 860f, 720f)
                lineTo(100f, 720f)
                quadTo(81f, 720f, 73f, 703.5f)
                quadTo(65f, 687f, 76f, 672f)
                close()
            }
        }.build()
        return _Landscape!!
    }

@Suppress("ObjectPropertyName")
private var _Landscape: ImageVector? = null
