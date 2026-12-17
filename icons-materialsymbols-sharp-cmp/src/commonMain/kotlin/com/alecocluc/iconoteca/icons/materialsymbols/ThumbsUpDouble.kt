package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ThumbsUpDouble: ImageVector
    get() {
        if (_ThumbsUpDouble != null) {
            return _ThumbsUpDouble!!
        }
        _ThumbsUpDouble = ImageVector.Builder(
            name = "ThumbsUpDouble",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(735f, 673f)
                lineTo(860f, 380f)
                lineTo(860f, 342f)
                lineTo(603f, 342f)
                lineTo(626f, 182f)
                lineTo(554f, 255f)
                lineTo(512f, 213f)
                lineTo(644f, 80f)
                lineTo(694f, 130f)
                lineTo(672f, 282f)
                lineTo(920f, 282f)
                lineTo(920f, 393f)
                lineTo(801f, 673f)
                lineTo(735f, 673f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 448f)
                lineTo(220f, 448f)
                lineTo(220f, 508f)
                lineTo(100f, 508f)
                lineTo(100f, 780f)
                lineTo(220f, 780f)
                lineTo(220f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 483f)
                lineTo(395f, 246f)
                lineTo(445f, 296f)
                lineTo(424f, 448f)
                lineTo(674f, 448f)
                lineTo(674f, 559f)
                lineTo(555f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(515f, 780f)
                lineTo(614f, 546f)
                lineTo(614f, 508f)
                lineTo(354f, 508f)
                lineTo(377f, 349f)
                lineTo(220f, 508f)
                lineTo(220f, 780f)
                close()
                moveTo(220f, 780f)
                lineTo(220f, 508f)
                lineTo(220f, 780f)
                close()
            }
        }.build()
        return _ThumbsUpDouble!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbsUpDouble: ImageVector? = null
