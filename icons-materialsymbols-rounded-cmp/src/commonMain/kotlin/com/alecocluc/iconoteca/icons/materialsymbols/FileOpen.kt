package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FileOpen: ImageVector
    get() {
        if (_FileOpen != null) {
            return _FileOpen!!
        }
        _FileOpen = ImageVector.Builder(
            name = "FileOpen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(535f, 80f)
                quadTo(547.44f, 80f, 558.72f, 85f)
                quadTo(570f, 90f, 578f, 98f)
                lineTo(782f, 302f)
                quadTo(790f, 310f, 795f, 321.28f)
                quadTo(800f, 332.56f, 800f, 345f)
                lineTo(800f, 560f)
                quadTo(800f, 572.75f, 791.32f, 581.37f)
                quadTo(782.65f, 590f, 769.82f, 590f)
                quadTo(757f, 590f, 748.5f, 581.37f)
                quadTo(740f, 572.75f, 740f, 560f)
                lineTo(740f, 360f)
                lineTo(550f, 360f)
                quadTo(537.25f, 360f, 528.63f, 351.37f)
                quadTo(520f, 342.75f, 520f, 330f)
                lineTo(520f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(600f, 820f)
                quadTo(612.75f, 820f, 621.38f, 828.68f)
                quadTo(630f, 837.35f, 630f, 850.18f)
                quadTo(630f, 863f, 621.38f, 871.5f)
                quadTo(612.75f, 880f, 600f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(750f, 753f)
                lineTo(750f, 848f)
                quadTo(750f, 860.75f, 741.32f, 869.37f)
                quadTo(732.65f, 878f, 719.82f, 878f)
                quadTo(707f, 878f, 698.5f, 869.37f)
                quadTo(690f, 860.75f, 690f, 848f)
                lineTo(690f, 680f)
                quadTo(690f, 667.25f, 698.63f, 658.62f)
                quadTo(707.25f, 650f, 720f, 650f)
                lineTo(888f, 650f)
                quadTo(900.75f, 650f, 909.38f, 658.68f)
                quadTo(918f, 667.35f, 918f, 680.18f)
                quadTo(918f, 693f, 909.38f, 701.5f)
                quadTo(900.75f, 710f, 888f, 710f)
                lineTo(792f, 710f)
                lineTo(899f, 817f)
                quadTo(908f, 826f, 908f, 838.16f)
                quadTo(908f, 850.32f, 899.39f, 859.16f)
                quadTo(890f, 868f, 877.53f, 868f)
                quadTo(865.07f, 868f, 856f, 859f)
                lineTo(750f, 753f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _FileOpen!!
    }

@Suppress("ObjectPropertyName")
private var _FileOpen: ImageVector? = null
