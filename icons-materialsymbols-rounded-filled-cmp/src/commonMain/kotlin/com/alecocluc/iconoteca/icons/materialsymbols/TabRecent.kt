package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TabRecent: ImageVector
    get() {
        if (_TabRecent != null) {
            return _TabRecent!!
        }
        _TabRecent = ImageVector.Builder(
            name = "TabRecent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(744f, 718f)
                lineTo(744f, 615f)
                quadTo(744f, 606f, 738f, 600f)
                quadTo(732f, 594f, 723f, 594f)
                quadTo(714f, 594f, 708f, 600f)
                quadTo(702f, 606f, 702f, 615f)
                lineTo(702f, 717f)
                quadTo(702f, 723f, 704.5f, 728.5f)
                quadTo(707f, 734f, 712f, 739f)
                lineTo(788f, 809f)
                quadTo(793f, 814f, 801f, 813.5f)
                quadTo(809f, 813f, 814f, 808f)
                quadTo(820f, 802f, 819.5f, 794f)
                quadTo(819f, 786f, 813f, 781f)
                lineTo(744f, 718f)
                close()
                moveTo(520f, 220f)
                lineTo(520f, 370f)
                quadTo(520f, 383f, 528.5f, 391.5f)
                quadTo(537f, 400f, 550f, 400f)
                lineTo(820f, 400f)
                lineTo(820f, 220f)
                lineTo(520f, 220f)
                close()
                moveTo(591f, 856f)
                quadTo(534f, 799f, 534f, 720f)
                quadTo(534f, 641f, 591f, 584f)
                quadTo(648f, 527f, 727f, 527f)
                quadTo(806f, 527f, 863f, 584f)
                quadTo(920f, 641f, 920f, 720f)
                quadTo(920f, 799f, 863f, 856f)
                quadTo(806f, 913f, 727f, 913f)
                quadTo(648f, 913f, 591f, 856f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 476f)
                quadTo(880f, 490f, 868.5f, 496f)
                quadTo(857f, 502f, 845f, 495f)
                quadTo(818f, 481f, 788.5f, 474f)
                quadTo(759f, 467f, 728f, 467f)
                quadTo(622f, 467f, 548f, 541f)
                quadTo(474f, 615f, 474f, 721f)
                quadTo(474f, 732f, 475f, 743.5f)
                quadTo(476f, 755f, 478f, 766f)
                quadTo(480f, 780f, 472.5f, 790f)
                quadTo(465f, 800f, 452f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _TabRecent!!
    }

@Suppress("ObjectPropertyName")
private var _TabRecent: ImageVector? = null
