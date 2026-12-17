package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Attachment: ImageVector
    get() {
        if (_Attachment != null) {
            return _Attachment!!
        }
        _Attachment = ImageVector.Builder(
            name = "Attachment",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(326f, 717f)
                quadTo(223f, 717f, 151.5f, 644.82f)
                quadTo(80f, 572.65f, 80f, 469.82f)
                quadTo(80f, 367f, 151.5f, 294.5f)
                quadTo(223f, 222f, 326f, 222f)
                lineTo(706f, 222f)
                quadTo(778.5f, 222f, 829.25f, 273.5f)
                quadTo(880f, 325f, 880f, 397f)
                quadTo(880f, 469f, 829.25f, 520.5f)
                quadTo(778.5f, 572f, 706f, 572f)
                lineTo(346f, 572f)
                quadTo(304f, 572f, 274f, 542f)
                quadTo(244f, 512f, 244f, 469.5f)
                quadTo(244f, 427f, 273.67f, 397f)
                quadTo(303.35f, 367f, 346f, 367f)
                lineTo(686f, 367f)
                quadTo(698.75f, 367f, 707.38f, 375.68f)
                quadTo(716f, 384.35f, 716f, 397.18f)
                quadTo(716f, 410f, 707.38f, 418.5f)
                quadTo(698.75f, 427f, 686f, 427f)
                lineTo(346f, 427f)
                quadTo(329f, 427f, 316.5f, 439.5f)
                quadTo(304f, 452f, 304f, 470.14f)
                quadTo(304f, 488.28f, 316.5f, 500.14f)
                quadTo(329f, 512f, 346f, 512f)
                lineTo(706f, 512f)
                quadTo(754f, 512f, 787f, 478.5f)
                quadTo(820f, 445f, 820f, 396.79f)
                quadTo(820f, 348.58f, 786.94f, 315.29f)
                quadTo(753.88f, 282f, 706f, 282f)
                lineTo(326f, 282f)
                quadTo(248f, 282f, 194f, 336.97f)
                quadTo(140f, 391.94f, 140f, 470f)
                quadTo(140f, 547.92f, 194f, 602.46f)
                quadTo(248f, 657f, 326f, 657f)
                lineTo(686f, 657f)
                quadTo(698.75f, 657f, 707.38f, 665.68f)
                quadTo(716f, 674.35f, 716f, 687.18f)
                quadTo(716f, 700f, 707.38f, 708.5f)
                quadTo(698.75f, 717f, 686f, 717f)
                lineTo(326f, 717f)
                close()
            }
        }.build()
        return _Attachment!!
    }

@Suppress("ObjectPropertyName")
private var _Attachment: ImageVector? = null
