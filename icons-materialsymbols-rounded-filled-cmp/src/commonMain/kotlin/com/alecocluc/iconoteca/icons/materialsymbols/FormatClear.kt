package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FormatClear: ImageVector
    get() {
        if (_FormatClear != null) {
            return _FormatClear!!
        }
        _FormatClear = ImageVector.Builder(
            name = "FormatClear",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(507f, 436f)
                lineTo(430f, 360f)
                lineTo(454f, 304f)
                lineTo(396f, 304f)
                quadTo(370f, 304f, 357.5f, 288f)
                quadTo(345f, 272f, 345f, 252f)
                quadTo(345f, 232f, 358f, 216f)
                quadTo(371f, 200f, 397f, 200f)
                lineTo(750f, 200f)
                quadTo(771f, 200f, 785.5f, 214.5f)
                quadTo(800f, 229f, 800f, 250f)
                quadTo(800f, 271f, 785.5f, 285.5f)
                quadTo(771f, 300f, 750f, 300f)
                lineTo(565f, 300f)
                lineTo(507f, 436f)
                close()
                moveTo(785f, 883f)
                lineTo(457f, 554f)
                lineTo(382f, 730f)
                quadTo(376f, 744f, 363.5f, 752f)
                quadTo(351f, 760f, 336f, 760f)
                quadTo(309f, 760f, 294f, 737.5f)
                quadTo(279f, 715f, 290f, 690f)
                lineTo(380f, 478f)
                lineTo(77f, 175f)
                quadTo(68f, 166f, 68f, 154f)
                quadTo(68f, 142f, 77f, 133f)
                quadTo(86f, 124f, 98f, 124f)
                quadTo(110f, 124f, 119f, 133f)
                lineTo(827f, 841f)
                quadTo(836f, 850f, 836f, 862f)
                quadTo(836f, 874f, 827f, 883f)
                quadTo(818f, 892f, 806f, 892f)
                quadTo(794f, 892f, 785f, 883f)
                close()
            }
        }.build()
        return _FormatClear!!
    }

@Suppress("ObjectPropertyName")
private var _FormatClear: ImageVector? = null
