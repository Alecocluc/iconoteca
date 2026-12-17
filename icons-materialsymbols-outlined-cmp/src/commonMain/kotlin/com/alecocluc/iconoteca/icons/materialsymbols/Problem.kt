package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Problem: ImageVector
    get() {
        if (_Problem != null) {
            return _Problem!!
        }
        _Problem = ImageVector.Builder(
            name = "Problem",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(282f, 629f)
                quadTo(291f, 620f, 291f, 608f)
                quadTo(291f, 596f, 282f, 587f)
                quadTo(273f, 578f, 261f, 578f)
                quadTo(249f, 578f, 240f, 587f)
                quadTo(231f, 596f, 231f, 608f)
                quadTo(231f, 620f, 240f, 629f)
                quadTo(249f, 638f, 261f, 638f)
                quadTo(273f, 638f, 282f, 629f)
                close()
                moveTo(231f, 508f)
                lineTo(291f, 508f)
                lineTo(291f, 317f)
                lineTo(231f, 317f)
                lineTo(231f, 508f)
                close()
                moveTo(410f, 588f)
                lineTo(729f, 588f)
                lineTo(729f, 528f)
                lineTo(410f, 528f)
                lineTo(410f, 588f)
                close()
                moveTo(410f, 417f)
                lineTo(729f, 417f)
                lineTo(729f, 357f)
                lineTo(410f, 357f)
                lineTo(410f, 417f)
                close()
                moveTo(132f, 800f)
                quadTo(108f, 800f, 90f, 782f)
                quadTo(72f, 764f, 72f, 740f)
                lineTo(72f, 220f)
                quadTo(72f, 196f, 90f, 178f)
                quadTo(108f, 160f, 132f, 160f)
                lineTo(828f, 160f)
                quadTo(852f, 160f, 870f, 178f)
                quadTo(888f, 196f, 888f, 220f)
                lineTo(888f, 740f)
                quadTo(888f, 764f, 870f, 782f)
                quadTo(852f, 800f, 828f, 800f)
                lineTo(132f, 800f)
                close()
                moveTo(132f, 740f)
                lineTo(828f, 740f)
                lineTo(828f, 220f)
                lineTo(132f, 220f)
                lineTo(132f, 740f)
                close()
                moveTo(132f, 740f)
                lineTo(132f, 220f)
                lineTo(132f, 740f)
                close()
            }
        }.build()
        return _Problem!!
    }

@Suppress("ObjectPropertyName")
private var _Problem: ImageVector? = null
