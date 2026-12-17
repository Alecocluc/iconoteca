package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Nat: ImageVector
    get() {
        if (_Nat != null) {
            return _Nat!!
        }
        _Nat = ImageVector.Builder(
            name = "Nat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(156f, 600f)
                quadTo(108f, 600f, 74f, 566f)
                quadTo(40f, 532f, 40f, 484f)
                quadTo(40f, 436f, 74f, 402f)
                quadTo(108f, 368f, 156f, 368f)
                quadTo(196f, 368f, 228f, 388f)
                quadTo(260f, 408f, 271f, 450f)
                lineTo(478f, 450f)
                lineTo(478f, 510f)
                lineTo(271f, 510f)
                quadTo(260f, 552f, 228f, 576f)
                quadTo(196f, 600f, 156f, 600f)
                close()
                moveTo(196f, 524f)
                quadTo(212f, 508f, 212f, 484f)
                quadTo(212f, 460f, 196f, 444f)
                quadTo(180f, 428f, 156f, 428f)
                quadTo(132f, 428f, 116f, 444f)
                quadTo(100f, 460f, 100f, 484f)
                quadTo(100f, 508f, 116f, 524f)
                quadTo(132f, 540f, 156f, 540f)
                quadTo(180f, 540f, 196f, 524f)
                close()
                moveTo(200f, 880f)
                lineTo(200f, 820f)
                quadTo(343f, 820f, 441.5f, 721.5f)
                quadTo(540f, 623f, 540f, 480f)
                quadTo(540f, 337f, 441.5f, 238.5f)
                quadTo(343f, 140f, 200f, 140f)
                lineTo(200f, 80f)
                quadTo(353f, 80f, 471f, 184.5f)
                quadTo(589f, 289f, 600f, 450f)
                lineTo(806f, 450f)
                lineTo(728f, 372f)
                lineTo(771f, 329f)
                lineTo(922f, 480f)
                lineTo(771f, 631f)
                lineTo(728f, 588f)
                lineTo(806f, 510f)
                lineTo(600f, 510f)
                quadTo(589f, 671f, 471f, 775.5f)
                quadTo(353f, 880f, 200f, 880f)
                close()
            }
        }.build()
        return _Nat!!
    }

@Suppress("ObjectPropertyName")
private var _Nat: ImageVector? = null
