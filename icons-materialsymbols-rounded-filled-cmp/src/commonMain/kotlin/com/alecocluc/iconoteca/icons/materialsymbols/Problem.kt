package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Problem: ImageVector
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
                moveTo(282.5f, 499.5f)
                quadTo(291f, 491f, 291f, 478f)
                lineTo(291f, 347f)
                quadTo(291f, 334f, 282.5f, 325.5f)
                quadTo(274f, 317f, 261f, 317f)
                quadTo(248f, 317f, 239.5f, 325.5f)
                quadTo(231f, 334f, 231f, 347f)
                lineTo(231f, 478f)
                quadTo(231f, 491f, 239.5f, 499.5f)
                quadTo(248f, 508f, 261f, 508f)
                quadTo(274f, 508f, 282.5f, 499.5f)
                close()
                moveTo(440f, 588f)
                lineTo(699f, 588f)
                quadTo(712f, 588f, 720.5f, 579.5f)
                quadTo(729f, 571f, 729f, 558f)
                quadTo(729f, 545f, 720.5f, 536.5f)
                quadTo(712f, 528f, 699f, 528f)
                lineTo(440f, 528f)
                quadTo(427f, 528f, 418.5f, 536.5f)
                quadTo(410f, 545f, 410f, 558f)
                quadTo(410f, 571f, 418.5f, 579.5f)
                quadTo(427f, 588f, 440f, 588f)
                close()
                moveTo(440f, 417f)
                lineTo(699f, 417f)
                quadTo(712f, 417f, 720.5f, 408.5f)
                quadTo(729f, 400f, 729f, 387f)
                quadTo(729f, 374f, 720.5f, 365.5f)
                quadTo(712f, 357f, 699f, 357f)
                lineTo(440f, 357f)
                quadTo(427f, 357f, 418.5f, 365.5f)
                quadTo(410f, 374f, 410f, 387f)
                quadTo(410f, 400f, 418.5f, 408.5f)
                quadTo(427f, 417f, 440f, 417f)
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
            }
        }.build()
        return _Problem!!
    }

@Suppress("ObjectPropertyName")
private var _Problem: ImageVector? = null
