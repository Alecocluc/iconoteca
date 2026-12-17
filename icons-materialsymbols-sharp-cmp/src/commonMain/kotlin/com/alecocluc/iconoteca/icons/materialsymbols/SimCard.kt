package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SimCard: ImageVector
    get() {
        if (_SimCard != null) {
            return _SimCard!!
        }
        _SimCard = ImageVector.Builder(
            name = "SimCard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(274f, 767f)
                lineTo(334f, 767f)
                lineTo(334f, 707f)
                lineTo(274f, 707f)
                lineTo(274f, 767f)
                close()
                moveTo(274f, 611f)
                lineTo(334f, 611f)
                lineTo(334f, 445f)
                lineTo(274f, 445f)
                lineTo(274f, 611f)
                close()
                moveTo(448f, 767f)
                lineTo(508f, 767f)
                lineTo(508f, 597f)
                lineTo(448f, 597f)
                lineTo(448f, 767f)
                close()
                moveTo(448f, 505f)
                lineTo(508f, 505f)
                lineTo(508f, 445f)
                lineTo(448f, 445f)
                lineTo(448f, 505f)
                close()
                moveTo(630f, 767f)
                lineTo(690f, 767f)
                lineTo(690f, 707f)
                lineTo(630f, 707f)
                lineTo(630f, 767f)
                close()
                moveTo(630f, 611f)
                lineTo(690f, 611f)
                lineTo(690f, 445f)
                lineTo(630f, 445f)
                lineTo(630f, 611f)
                close()
                moveTo(160f, 880f)
                lineTo(160f, 319f)
                lineTo(399f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(426f, 140f)
                lineTo(220f, 346.12f)
                lineTo(220f, 820f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _SimCard!!
    }

@Suppress("ObjectPropertyName")
private var _SimCard: ImageVector? = null
