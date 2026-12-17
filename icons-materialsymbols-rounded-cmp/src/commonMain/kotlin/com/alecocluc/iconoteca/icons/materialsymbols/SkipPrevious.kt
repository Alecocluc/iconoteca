package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SkipPrevious: ImageVector
    get() {
        if (_SkipPrevious != null) {
            return _SkipPrevious!!
        }
        _SkipPrevious = ImageVector.Builder(
            name = "SkipPrevious",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 690f)
                lineTo(220f, 270f)
                quadTo(220f, 257f, 228.5f, 248.5f)
                quadTo(237f, 240f, 250f, 240f)
                quadTo(263f, 240f, 271.5f, 248.5f)
                quadTo(280f, 257f, 280f, 270f)
                lineTo(280f, 690f)
                quadTo(280f, 703f, 271.5f, 711.5f)
                quadTo(263f, 720f, 250f, 720f)
                quadTo(237f, 720f, 228.5f, 711.5f)
                quadTo(220f, 703f, 220f, 690f)
                close()
                moveTo(693f, 687f)
                lineTo(430f, 505f)
                quadTo(423f, 500f, 420f, 493.5f)
                quadTo(417f, 487f, 417f, 480f)
                quadTo(417f, 473f, 420f, 466.5f)
                quadTo(423f, 460f, 430f, 455f)
                lineTo(693f, 273f)
                quadTo(697f, 270f, 701f, 268.5f)
                quadTo(705f, 267f, 710f, 267f)
                quadTo(722f, 267f, 731f, 275f)
                quadTo(740f, 283f, 740f, 297f)
                lineTo(740f, 663f)
                quadTo(740f, 677f, 731f, 685f)
                quadTo(722f, 693f, 710f, 693f)
                quadTo(705f, 693f, 701f, 691.5f)
                quadTo(697f, 690f, 693f, 687f)
                close()
                moveTo(680f, 480f)
                close()
                moveTo(680f, 605f)
                lineTo(680f, 355f)
                lineTo(499f, 480f)
                lineTo(680f, 605f)
                close()
            }
        }.build()
        return _SkipPrevious!!
    }

@Suppress("ObjectPropertyName")
private var _SkipPrevious: ImageVector? = null
