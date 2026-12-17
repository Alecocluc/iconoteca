package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TypeSpecimen: ImageVector
    get() {
        if (_TypeSpecimen != null) {
            return _TypeSpecimen!!
        }
        _TypeSpecimen = ImageVector.Builder(
            name = "TypeSpecimen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(372f, 600f)
                lineTo(416f, 600f)
                lineTo(455f, 500f)
                lineTo(625f, 500f)
                lineTo(664f, 600f)
                lineTo(708f, 600f)
                lineTo(561f, 240f)
                lineTo(519f, 240f)
                lineTo(372f, 600f)
                close()
                moveTo(469f, 464f)
                lineTo(538f, 286f)
                lineTo(542f, 286f)
                lineTo(611f, 464f)
                lineTo(469f, 464f)
                close()
                moveTo(200f, 760f)
                lineTo(200f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(260f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 700f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(260f, 140f)
                lineTo(260f, 700f)
                lineTo(260f, 140f)
                close()
            }
        }.build()
        return _TypeSpecimen!!
    }

@Suppress("ObjectPropertyName")
private var _TypeSpecimen: ImageVector? = null
