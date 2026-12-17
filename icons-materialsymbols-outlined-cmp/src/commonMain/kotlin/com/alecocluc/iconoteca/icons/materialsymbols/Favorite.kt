package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Favorite: ImageVector
    get() {
        if (_Favorite != null) {
            return _Favorite!!
        }
        _Favorite = ImageVector.Builder(
            name = "Favorite",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 839f)
                lineTo(439f, 802f)
                quadTo(333.23f, 704.88f, 264.12f, 634.44f)
                quadTo(195f, 564f, 154f, 508.5f)
                quadTo(113f, 453f, 96.5f, 408f)
                quadTo(80f, 363f, 80f, 317f)
                quadTo(80f, 226.85f, 140.5f, 166.42f)
                quadTo(201f, 106f, 290f, 106f)
                quadTo(347f, 106f, 395.5f, 133f)
                quadTo(444f, 160f, 480f, 211f)
                quadTo(522f, 157f, 569f, 131.5f)
                quadTo(616f, 106f, 670f, 106f)
                quadTo(759f, 106f, 819.5f, 166.42f)
                quadTo(880f, 226.85f, 880f, 317f)
                quadTo(880f, 363f, 863.5f, 408f)
                quadTo(847f, 453f, 806f, 508.5f)
                quadTo(765f, 564f, 695.88f, 634.44f)
                quadTo(626.77f, 704.88f, 521f, 802f)
                lineTo(480f, 839f)
                close()
                moveTo(480f, 760f)
                quadTo(581.24f, 667f, 646.62f, 600.5f)
                quadTo(712f, 534f, 750.5f, 484f)
                quadTo(789f, 434f, 804.5f, 394.86f)
                quadTo(820f, 355.73f, 820f, 317.14f)
                quadTo(820f, 251f, 778f, 208.5f)
                quadTo(736f, 166f, 670.22f, 166f)
                quadTo(618.7f, 166f, 574.85f, 197.5f)
                quadTo(531f, 229f, 504f, 286f)
                lineTo(455f, 286f)
                quadTo(429f, 230f, 385.15f, 198f)
                quadTo(341.3f, 166f, 289.78f, 166f)
                quadTo(224f, 166f, 182f, 208.5f)
                quadTo(140f, 251f, 140f, 317.32f)
                quadTo(140f, 356f, 155.5f, 395.5f)
                quadTo(171f, 435f, 209.5f, 485.5f)
                quadTo(248f, 536f, 314f, 602f)
                quadTo(380f, 668f, 480f, 760f)
                close()
                moveTo(480f, 463f)
                close()
            }
        }.build()
        return _Favorite!!
    }

@Suppress("ObjectPropertyName")
private var _Favorite: ImageVector? = null
