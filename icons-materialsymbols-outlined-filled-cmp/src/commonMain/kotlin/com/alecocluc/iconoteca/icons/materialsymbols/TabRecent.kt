package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TabRecent: ImageVector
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
                moveTo(801f, 821f)
                lineTo(828f, 794f)
                lineTo(744f, 718f)
                lineTo(744f, 594f)
                lineTo(702f, 594f)
                lineTo(702f, 730f)
                lineTo(801f, 821f)
                close()
                moveTo(520f, 400f)
                lineTo(820f, 400f)
                lineTo(820f, 220f)
                lineTo(520f, 220f)
                lineTo(520f, 400f)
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
                lineTo(880f, 518f)
                quadTo(847f, 492f, 808.5f, 479.5f)
                quadTo(770f, 467f, 728f, 467f)
                quadTo(622f, 467f, 548f, 541f)
                quadTo(474f, 615f, 474f, 721f)
                quadTo(474f, 740f, 477.5f, 761f)
                quadTo(481f, 782f, 487f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _TabRecent!!
    }

@Suppress("ObjectPropertyName")
private var _TabRecent: ImageVector? = null
