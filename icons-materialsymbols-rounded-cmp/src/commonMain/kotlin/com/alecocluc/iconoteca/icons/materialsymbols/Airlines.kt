package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Airlines: ImageVector
    get() {
        if (_Airlines != null) {
            return _Airlines!!
        }
        _Airlines = ImageVector.Builder(
            name = "Airlines",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(194f, 740f)
                lineTo(711f, 740f)
                lineTo(808f, 220f)
                lineTo(551f, 220f)
                lineTo(194f, 740f)
                close()
                moveTo(96f, 777f)
                lineTo(502f, 186f)
                quadTo(510f, 174f, 523.36f, 167f)
                quadTo(536.73f, 160f, 552f, 160f)
                lineTo(808f, 160f)
                quadTo(836.61f, 160f, 854.31f, 181.5f)
                quadTo(872f, 203f, 867f, 231f)
                lineTo(765f, 776f)
                quadTo(763f, 787f, 754.44f, 793.5f)
                quadTo(745.89f, 800f, 735f, 800f)
                lineTo(109f, 800f)
                quadTo(99.61f, 800f, 95.3f, 792.5f)
                quadTo(91f, 785f, 96f, 777f)
                close()
                moveTo(579.58f, 540f)
                quadTo(613f, 540f, 636.5f, 516.92f)
                quadTo(660f, 493.85f, 660f, 460.42f)
                quadTo(660f, 427f, 636.72f, 403.5f)
                quadTo(613.44f, 380f, 579.72f, 380f)
                quadTo(546f, 380f, 523f, 403.28f)
                quadTo(500f, 426.56f, 500f, 460.28f)
                quadTo(500f, 494f, 523.08f, 517f)
                quadTo(546.15f, 540f, 579.58f, 540f)
                close()
                moveTo(194f, 740f)
                lineTo(711f, 740f)
                lineTo(194f, 740f)
                close()
            }
        }.build()
        return _Airlines!!
    }

@Suppress("ObjectPropertyName")
private var _Airlines: ImageVector? = null
