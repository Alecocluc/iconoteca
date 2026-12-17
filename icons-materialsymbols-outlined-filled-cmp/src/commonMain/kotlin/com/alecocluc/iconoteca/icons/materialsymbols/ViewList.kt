package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ViewList: ImageVector
    get() {
        if (_ViewList != null) {
            return _ViewList!!
        }
        _ViewList = ImageVector.Builder(
            name = "ViewList",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 800f)
                lineTo(820f, 800f)
                quadTo(844.75f, 800f, 862.38f, 782.37f)
                quadTo(880f, 764.75f, 880f, 740f)
                lineTo(880f, 626f)
                lineTo(350f, 626f)
                lineTo(350f, 800f)
                close()
                moveTo(80f, 334f)
                lineTo(290f, 334f)
                lineTo(290f, 160f)
                lineTo(140f, 160f)
                quadTo(115.25f, 160f, 97.63f, 177.62f)
                quadTo(80f, 195.25f, 80f, 220f)
                lineTo(80f, 334f)
                close()
                moveTo(80f, 567f)
                lineTo(290f, 567f)
                lineTo(290f, 394f)
                lineTo(80f, 394f)
                lineTo(80f, 567f)
                close()
                moveTo(140f, 800f)
                lineTo(290f, 800f)
                lineTo(290f, 626f)
                lineTo(80f, 626f)
                lineTo(80f, 740f)
                quadTo(80f, 764.75f, 97.63f, 782.37f)
                quadTo(115.25f, 800f, 140f, 800f)
                close()
                moveTo(350f, 567f)
                lineTo(880f, 567f)
                lineTo(880f, 394f)
                lineTo(350f, 394f)
                lineTo(350f, 567f)
                close()
                moveTo(350f, 334f)
                lineTo(880f, 334f)
                lineTo(880f, 220f)
                quadTo(880f, 195.25f, 862.38f, 177.62f)
                quadTo(844.75f, 160f, 820f, 160f)
                lineTo(350f, 160f)
                lineTo(350f, 334f)
                close()
            }
        }.build()
        return _ViewList!!
    }

@Suppress("ObjectPropertyName")
private var _ViewList: ImageVector? = null
