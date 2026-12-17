package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SdCard: ImageVector
    get() {
        if (_SdCard != null) {
            return _SdCard!!
        }
        _SdCard = ImageVector.Builder(
            name = "SdCard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(383f, 432f)
                lineTo(443f, 432f)
                lineTo(443f, 275f)
                lineTo(383f, 275f)
                lineTo(383f, 432f)
                close()
                moveTo(502f, 432f)
                lineTo(562f, 432f)
                lineTo(562f, 275f)
                lineTo(502f, 275f)
                lineTo(502f, 432f)
                close()
                moveTo(621f, 432f)
                lineTo(681f, 432f)
                lineTo(681f, 275f)
                lineTo(621f, 275f)
                lineTo(621f, 432f)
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
        return _SdCard!!
    }

@Suppress("ObjectPropertyName")
private var _SdCard: ImageVector? = null
