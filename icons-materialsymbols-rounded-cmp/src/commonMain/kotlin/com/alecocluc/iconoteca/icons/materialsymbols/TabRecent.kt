package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TabRecent: ImageVector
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
                moveTo(863f, 856f)
                quadTo(920f, 799f, 920f, 720f)
                quadTo(920f, 641f, 863f, 584f)
                quadTo(806f, 527f, 727f, 527f)
                quadTo(648f, 527f, 591f, 584f)
                quadTo(534f, 641f, 534f, 720f)
                quadTo(534f, 799f, 591f, 856f)
                quadTo(648f, 913f, 727f, 913f)
                quadTo(806f, 913f, 863f, 856f)
                close()
                moveTo(744f, 718f)
                lineTo(813f, 781f)
                quadTo(819f, 786f, 819.5f, 794f)
                quadTo(820f, 802f, 814f, 808f)
                quadTo(809f, 813f, 801f, 813.5f)
                quadTo(793f, 814f, 788f, 809f)
                lineTo(712f, 739f)
                quadTo(707f, 734.45f, 704.5f, 728.76f)
                quadTo(702f, 723.07f, 702f, 717f)
                lineTo(702f, 614.97f)
                quadTo(702f, 606f, 708f, 600f)
                quadTo(714f, 594f, 723f, 594f)
                quadTo(732f, 594f, 738f, 600f)
                quadTo(744f, 606f, 744f, 614.96f)
                lineTo(744f, 718f)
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
                lineTo(880f, 471f)
                quadTo(880f, 483.75f, 871.32f, 492.37f)
                quadTo(862.65f, 501f, 849.82f, 501f)
                quadTo(837f, 501f, 828.5f, 492.54f)
                quadTo(820f, 484.08f, 820f, 471f)
                lineTo(820f, 400f)
                lineTo(550f, 400f)
                quadTo(537.25f, 400f, 528.63f, 391.37f)
                quadTo(520f, 382.75f, 520f, 370f)
                lineTo(520f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(445f, 740f)
                quadTo(457.75f, 740f, 466.38f, 748.68f)
                quadTo(475f, 757.35f, 475f, 770.18f)
                quadTo(475f, 783f, 466.38f, 791.5f)
                quadTo(457.75f, 800f, 445f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 721f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _TabRecent!!
    }

@Suppress("ObjectPropertyName")
private var _TabRecent: ImageVector? = null
