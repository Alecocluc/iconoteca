package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FileOpen: ImageVector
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
                moveTo(720f, 650f)
                lineTo(888f, 650f)
                quadTo(901f, 650f, 909.5f, 658.5f)
                quadTo(918f, 667f, 918f, 680f)
                quadTo(918f, 693f, 909.5f, 701.5f)
                quadTo(901f, 710f, 888f, 710f)
                lineTo(792f, 710f)
                lineTo(899f, 817f)
                quadTo(908f, 826f, 908f, 838f)
                quadTo(908f, 850f, 899f, 859f)
                quadTo(890f, 868f, 877.5f, 868f)
                quadTo(865f, 868f, 856f, 859f)
                lineTo(750f, 753f)
                lineTo(750f, 848f)
                quadTo(750f, 861f, 741.5f, 869.5f)
                quadTo(733f, 878f, 720f, 878f)
                quadTo(707f, 878f, 698.5f, 869.5f)
                quadTo(690f, 861f, 690f, 848f)
                lineTo(690f, 680f)
                quadTo(690f, 667f, 698.5f, 658.5f)
                quadTo(707f, 650f, 720f, 650f)
                close()
                moveTo(520f, 140f)
                lineTo(520f, 330f)
                quadTo(520f, 343f, 528.5f, 351.5f)
                quadTo(537f, 360f, 550f, 360f)
                lineTo(740f, 360f)
                lineTo(520f, 140f)
                close()
                moveTo(220f, 80f)
                lineTo(535f, 80f)
                quadTo(547f, 80f, 558.5f, 85f)
                quadTo(570f, 90f, 578f, 98f)
                lineTo(782f, 302f)
                quadTo(790f, 310f, 795f, 321.5f)
                quadTo(800f, 333f, 800f, 345f)
                lineTo(800f, 560f)
                quadTo(800f, 573f, 791.5f, 581.5f)
                quadTo(783f, 590f, 770f, 590f)
                lineTo(660f, 590f)
                quadTo(647f, 590f, 638.5f, 598.5f)
                quadTo(630f, 607f, 630f, 620f)
                lineTo(630f, 850f)
                quadTo(630f, 863f, 621.5f, 871.5f)
                quadTo(613f, 880f, 600f, 880f)
                lineTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                close()
            }
        }.build()
        return _FileOpen!!
    }

@Suppress("ObjectPropertyName")
private var _FileOpen: ImageVector? = null
