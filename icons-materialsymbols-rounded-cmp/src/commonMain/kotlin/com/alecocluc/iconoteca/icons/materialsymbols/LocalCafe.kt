package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LocalCafe: ImageVector
    get() {
        if (_LocalCafe != null) {
            return _LocalCafe!!
        }
        _LocalCafe = ImageVector.Builder(
            name = "LocalCafe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 840f)
                quadTo(177.25f, 840f, 168.63f, 831.32f)
                quadTo(160f, 822.65f, 160f, 809.82f)
                quadTo(160f, 797f, 168.63f, 788.5f)
                quadTo(177.25f, 780f, 190f, 780f)
                lineTo(770f, 780f)
                quadTo(782.75f, 780f, 791.38f, 788.68f)
                quadTo(800f, 797.35f, 800f, 810.18f)
                quadTo(800f, 823f, 791.38f, 831.5f)
                quadTo(782.75f, 840f, 770f, 840f)
                lineTo(190f, 840f)
                close()
                moveTo(311f, 700f)
                quadTo(248f, 700f, 204f, 656.5f)
                quadTo(160f, 613f, 160f, 550f)
                lineTo(160f, 180f)
                quadTo(160f, 155.25f, 177.63f, 137.62f)
                quadTo(195.25f, 120f, 220f, 120f)
                lineTo(820f, 120f)
                quadTo(844.75f, 120f, 862.38f, 137.62f)
                quadTo(880f, 155.25f, 880f, 180f)
                lineTo(880f, 340f)
                quadTo(880f, 364.75f, 862.38f, 382.37f)
                quadTo(844.75f, 400f, 820f, 400f)
                lineTo(724f, 400f)
                lineTo(724f, 550f)
                quadTo(724f, 613f, 680f, 656.5f)
                quadTo(636f, 700f, 573f, 700f)
                lineTo(311f, 700f)
                close()
                moveTo(311f, 640f)
                lineTo(572.98f, 640f)
                quadTo(609f, 640f, 636.5f, 612.5f)
                quadTo(664f, 585f, 664f, 550f)
                lineTo(664f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 550f)
                quadTo(220f, 585f, 248f, 612.5f)
                quadTo(276f, 640f, 311f, 640f)
                close()
                moveTo(724f, 340f)
                lineTo(820f, 340f)
                lineTo(820f, 180f)
                lineTo(724f, 180f)
                lineTo(724f, 340f)
                close()
                moveTo(311f, 640f)
                lineTo(220f, 640f)
                lineTo(664f, 640f)
                lineTo(311f, 640f)
                close()
            }
        }.build()
        return _LocalCafe!!
    }

@Suppress("ObjectPropertyName")
private var _LocalCafe: ImageVector? = null
