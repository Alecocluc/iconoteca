package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ErrorMed: ImageVector
    get() {
        if (_ErrorMed != null) {
            return _ErrorMed!!
        }
        _ErrorMed = ImageVector.Builder(
            name = "ErrorMed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(369f, 480f)
                lineTo(431f, 565f)
                quadTo(436f, 571f, 443f, 571f)
                quadTo(450f, 571f, 455f, 565f)
                lineTo(517f, 480f)
                lineTo(578f, 565f)
                quadTo(583f, 571f, 590.5f, 571f)
                quadTo(598f, 571f, 603f, 565f)
                lineTo(688f, 447f)
                quadTo(696f, 437f, 694f, 425f)
                quadTo(692f, 413f, 682f, 405f)
                quadTo(672f, 397f, 660f, 399.5f)
                quadTo(648f, 402f, 640f, 412f)
                lineTo(590f, 480f)
                lineTo(529f, 395f)
                quadTo(524f, 389f, 516.5f, 389f)
                quadTo(509f, 389f, 504f, 395f)
                lineTo(443f, 480f)
                lineTo(381f, 395f)
                quadTo(376f, 389f, 369f, 389f)
                quadTo(362f, 389f, 357f, 395f)
                lineTo(271f, 513f)
                quadTo(263f, 523f, 265.5f, 535f)
                quadTo(268f, 547f, 278f, 555f)
                quadTo(288f, 563f, 300f, 560.5f)
                quadTo(312f, 558f, 320f, 548f)
                lineTo(369f, 480f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ErrorMed!!
    }

@Suppress("ObjectPropertyName")
private var _ErrorMed: ImageVector? = null
