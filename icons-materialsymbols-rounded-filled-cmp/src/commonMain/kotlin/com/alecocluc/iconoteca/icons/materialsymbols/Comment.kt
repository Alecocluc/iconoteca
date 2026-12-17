package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Comment: ImageVector
    get() {
        if (_Comment != null) {
            return _Comment!!
        }
        _Comment = ImageVector.Builder(
            name = "Comment",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 560f)
                lineTo(690f, 560f)
                quadTo(703f, 560f, 711.5f, 551.5f)
                quadTo(720f, 543f, 720f, 530f)
                quadTo(720f, 517f, 711.5f, 508.5f)
                quadTo(703f, 500f, 690f, 500f)
                lineTo(270f, 500f)
                quadTo(257f, 500f, 248.5f, 508.5f)
                quadTo(240f, 517f, 240f, 530f)
                quadTo(240f, 543f, 248.5f, 551.5f)
                quadTo(257f, 560f, 270f, 560f)
                close()
                moveTo(270f, 430f)
                lineTo(690f, 430f)
                quadTo(703f, 430f, 711.5f, 421.5f)
                quadTo(720f, 413f, 720f, 400f)
                quadTo(720f, 387f, 711.5f, 378.5f)
                quadTo(703f, 370f, 690f, 370f)
                lineTo(270f, 370f)
                quadTo(257f, 370f, 248.5f, 378.5f)
                quadTo(240f, 387f, 240f, 400f)
                quadTo(240f, 413f, 248.5f, 421.5f)
                quadTo(257f, 430f, 270f, 430f)
                close()
                moveTo(270f, 300f)
                lineTo(690f, 300f)
                quadTo(703f, 300f, 711.5f, 291.5f)
                quadTo(720f, 283f, 720f, 270f)
                quadTo(720f, 257f, 711.5f, 248.5f)
                quadTo(703f, 240f, 690f, 240f)
                lineTo(270f, 240f)
                quadTo(257f, 240f, 248.5f, 248.5f)
                quadTo(240f, 257f, 240f, 270f)
                quadTo(240f, 283f, 248.5f, 291.5f)
                quadTo(257f, 300f, 270f, 300f)
                close()
                moveTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 808f)
                quadTo(880f, 828f, 861.5f, 835.5f)
                quadTo(843f, 843f, 829f, 829f)
                lineTo(720f, 720f)
                lineTo(140f, 720f)
                close()
            }
        }.build()
        return _Comment!!
    }

@Suppress("ObjectPropertyName")
private var _Comment: ImageVector? = null
