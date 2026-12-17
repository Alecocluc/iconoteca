package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TabRecent: ImageVector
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
                moveTo(801f, 821f)
                lineTo(828f, 794f)
                lineTo(744f, 718f)
                lineTo(744f, 594f)
                lineTo(702f, 594f)
                lineTo(702f, 729.78f)
                lineTo(801f, 821f)
                close()
                moveTo(520f, 400f)
                lineTo(820f, 400f)
                lineTo(820f, 484f)
                quadTo(837f, 490f, 851.5f, 498.5f)
                quadTo(866f, 507f, 880f, 518f)
                lineTo(880f, 220f)
                quadTo(880f, 196f, 862f, 178f)
                quadTo(844f, 160f, 820f, 160f)
                lineTo(140f, 160f)
                quadTo(116f, 160f, 98f, 178f)
                quadTo(80f, 196f, 80f, 220f)
                lineTo(80f, 740f)
                quadTo(80f, 764f, 98f, 782f)
                quadTo(116f, 800f, 140f, 800f)
                lineTo(487f, 800f)
                quadTo(482f, 785.83f, 479.5f, 770.92f)
                quadTo(477f, 756f, 475f, 740f)
                lineTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(520f, 220f)
                lineTo(520f, 400f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 721f)
                lineTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _TabRecent!!
    }

@Suppress("ObjectPropertyName")
private var _TabRecent: ImageVector? = null
