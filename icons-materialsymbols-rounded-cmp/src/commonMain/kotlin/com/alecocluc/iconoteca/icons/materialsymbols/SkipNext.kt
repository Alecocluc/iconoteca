package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SkipNext: ImageVector
    get() {
        if (_SkipNext != null) {
            return _SkipNext!!
        }
        _SkipNext = ImageVector.Builder(
            name = "SkipNext",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(680f, 690f)
                lineTo(680f, 270f)
                quadTo(680f, 257f, 688.5f, 248.5f)
                quadTo(697f, 240f, 710f, 240f)
                quadTo(723f, 240f, 731.5f, 248.5f)
                quadTo(740f, 257f, 740f, 270f)
                lineTo(740f, 690f)
                quadTo(740f, 703f, 731.5f, 711.5f)
                quadTo(723f, 720f, 710f, 720f)
                quadTo(697f, 720f, 688.5f, 711.5f)
                quadTo(680f, 703f, 680f, 690f)
                close()
                moveTo(220f, 663f)
                lineTo(220f, 297f)
                quadTo(220f, 283f, 229f, 275f)
                quadTo(238f, 267f, 250f, 267f)
                quadTo(255f, 267f, 259f, 268.5f)
                quadTo(263f, 270f, 267f, 273f)
                lineTo(530f, 455f)
                quadTo(537f, 460f, 540f, 466.5f)
                quadTo(543f, 473f, 543f, 480f)
                quadTo(543f, 487f, 540f, 493.5f)
                quadTo(537f, 500f, 530f, 505f)
                lineTo(267f, 687f)
                quadTo(263f, 690f, 259f, 691.5f)
                quadTo(255f, 693f, 250f, 693f)
                quadTo(238f, 693f, 229f, 685f)
                quadTo(220f, 677f, 220f, 663f)
                close()
                moveTo(280f, 480f)
                close()
                moveTo(280f, 605f)
                lineTo(461f, 480f)
                lineTo(280f, 355f)
                lineTo(280f, 605f)
                close()
            }
        }.build()
        return _SkipNext!!
    }

@Suppress("ObjectPropertyName")
private var _SkipNext: ImageVector? = null
