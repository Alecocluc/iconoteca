package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LocalAtm: ImageVector
    get() {
        if (_LocalAtm != null) {
            return _LocalAtm!!
        }
        _LocalAtm = ImageVector.Builder(
            name = "LocalAtm",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(453f, 686f)
                lineTo(513f, 686f)
                lineTo(513f, 641f)
                lineTo(561f, 641f)
                quadTo(576f, 641f, 585.5f, 629f)
                quadTo(595f, 617f, 595f, 602f)
                lineTo(595f, 487.26f)
                quadTo(595f, 471f, 585.5f, 459.5f)
                quadTo(576f, 448f, 561f, 448f)
                lineTo(425f, 448f)
                lineTo(425f, 379f)
                lineTo(595f, 379f)
                lineTo(595f, 319f)
                lineTo(513f, 319f)
                lineTo(513f, 274f)
                lineTo(453f, 274f)
                lineTo(453f, 319f)
                lineTo(404f, 319f)
                quadTo(389f, 319f, 377f, 331f)
                quadTo(365f, 343f, 365f, 359.12f)
                lineTo(365f, 472.88f)
                quadTo(365f, 489f, 377f, 498.5f)
                quadTo(389f, 508f, 404f, 508f)
                lineTo(535f, 508f)
                lineTo(535f, 581f)
                lineTo(365f, 581f)
                lineTo(365f, 641f)
                lineTo(453f, 641f)
                lineTo(453f, 686f)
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
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _LocalAtm!!
    }

@Suppress("ObjectPropertyName")
private var _LocalAtm: ImageVector? = null
