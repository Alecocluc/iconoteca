package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ChessPawn: ImageVector
    get() {
        if (_ChessPawn != null) {
            return _ChessPawn!!
        }
        _ChessPawn = ImageVector.Builder(
            name = "ChessPawn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(195.25f, 880f, 177.63f, 862.37f)
                quadTo(160f, 844.75f, 160f, 820f)
                lineTo(160f, 721f)
                quadTo(160f, 707f, 167f, 694f)
                quadTo(174f, 681f, 185f, 673f)
                quadTo(270f, 608f, 305.5f, 543.5f)
                quadTo(341f, 479f, 355f, 430f)
                lineTo(273f, 430f)
                quadTo(260.25f, 430f, 251.63f, 421.32f)
                quadTo(243f, 412.65f, 243f, 399.82f)
                quadTo(243f, 387f, 251.63f, 378.5f)
                quadTo(260.25f, 370f, 273f, 370f)
                lineTo(348f, 370f)
                quadTo(328f, 347f, 316.5f, 317.51f)
                quadTo(305f, 288.03f, 305f, 255f)
                quadTo(305f, 182.08f, 356.04f, 131.04f)
                quadTo(407.08f, 80f, 480f, 80f)
                quadTo(552f, 80f, 603.5f, 131.04f)
                quadTo(655f, 182.08f, 655f, 255f)
                quadTo(655f, 288.03f, 643.5f, 317.51f)
                quadTo(632f, 347f, 612f, 370f)
                lineTo(687f, 370f)
                quadTo(699.75f, 370f, 708.38f, 378.68f)
                quadTo(717f, 387.35f, 717f, 400.18f)
                quadTo(717f, 413f, 708.38f, 421.5f)
                quadTo(699.75f, 430f, 687f, 430f)
                lineTo(605f, 430f)
                quadTo(619f, 479f, 654.5f, 543.5f)
                quadTo(690f, 608f, 775f, 673f)
                quadTo(786.36f, 681.87f, 793.18f, 694.43f)
                quadTo(800f, 707f, 800f, 721f)
                lineTo(800f, 820f)
                quadTo(800f, 844.75f, 782.38f, 862.37f)
                quadTo(764.75f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 723f)
                quadTo(647f, 650f, 602f, 567.5f)
                quadTo(557f, 485f, 543f, 430f)
                lineTo(417f, 430f)
                quadTo(403f, 485f, 358f, 567.5f)
                quadTo(313f, 650f, 220f, 723f)
                lineTo(220f, 820f)
                close()
                moveTo(479.79f, 370f)
                quadTo(528f, 370f, 561.5f, 336.71f)
                quadTo(595f, 303.42f, 595f, 255.21f)
                quadTo(595f, 207f, 561.71f, 173.5f)
                quadTo(528.42f, 140f, 480.21f, 140f)
                quadTo(432f, 140f, 398.5f, 173.29f)
                quadTo(365f, 206.58f, 365f, 254.79f)
                quadTo(365f, 303f, 398.29f, 336.5f)
                quadTo(431.58f, 370f, 479.79f, 370f)
                close()
                moveTo(480f, 255f)
                close()
                moveTo(480f, 820f)
                close()
            }
        }.build()
        return _ChessPawn!!
    }

@Suppress("ObjectPropertyName")
private var _ChessPawn: ImageVector? = null
