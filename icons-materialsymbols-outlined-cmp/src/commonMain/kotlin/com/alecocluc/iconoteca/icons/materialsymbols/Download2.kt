package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Download2: ImageVector
    get() {
        if (_Download2 != null) {
            return _Download2!!
        }
        _Download2 = ImageVector.Builder(
            name = "Download2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 820f)
                lineTo(800f, 820f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(479f, 720f)
                lineTo(199f, 360f)
                lineTo(359f, 360f)
                lineTo(359f, 80f)
                lineTo(599f, 80f)
                lineTo(599f, 360f)
                lineTo(760f, 360f)
                lineTo(479f, 720f)
                close()
                moveTo(479f, 622f)
                lineTo(623f, 437f)
                lineTo(539f, 437f)
                lineTo(539f, 140f)
                lineTo(419f, 140f)
                lineTo(419f, 437f)
                lineTo(335f, 437f)
                lineTo(479f, 622f)
                close()
                moveTo(479f, 437f)
                close()
            }
        }.build()
        return _Download2!!
    }

@Suppress("ObjectPropertyName")
private var _Download2: ImageVector? = null
