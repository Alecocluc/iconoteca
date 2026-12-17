package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ChromeReaderMode: ImageVector
    get() {
        if (_ChromeReaderMode != null) {
            return _ChromeReaderMode!!
        }
        _ChromeReaderMode = ImageVector.Builder(
            name = "ChromeReaderMode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                lineTo(450f, 740f)
                lineTo(450f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(510f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(510f, 220f)
                lineTo(510f, 740f)
                close()
                moveTo(752f, 602f)
                quadTo(762.83f, 602f, 769.92f, 594.88f)
                quadTo(777f, 587.77f, 777f, 576.88f)
                quadTo(777f, 566f, 769.92f, 559f)
                quadTo(762.83f, 552f, 752f, 552f)
                lineTo(579f, 552f)
                quadTo(568.17f, 552f, 561.08f, 559.12f)
                quadTo(554f, 566.23f, 554f, 577.12f)
                quadTo(554f, 588f, 561.08f, 595f)
                quadTo(568.17f, 602f, 579f, 602f)
                lineTo(752f, 602f)
                close()
                moveTo(752f, 493f)
                quadTo(762.83f, 493f, 769.92f, 485.88f)
                quadTo(777f, 478.77f, 777f, 467.88f)
                quadTo(777f, 457f, 769.92f, 450f)
                quadTo(762.83f, 443f, 752f, 443f)
                lineTo(579f, 443f)
                quadTo(568.17f, 443f, 561.08f, 450.12f)
                quadTo(554f, 457.23f, 554f, 468.12f)
                quadTo(554f, 479f, 561.08f, 486f)
                quadTo(568.17f, 493f, 579f, 493f)
                lineTo(752f, 493f)
                close()
                moveTo(752f, 384f)
                quadTo(762.83f, 384f, 769.92f, 376.88f)
                quadTo(777f, 369.77f, 777f, 358.88f)
                quadTo(777f, 348f, 769.92f, 341f)
                quadTo(762.83f, 334f, 752f, 334f)
                lineTo(579f, 334f)
                quadTo(568.17f, 334f, 561.08f, 341.12f)
                quadTo(554f, 348.23f, 554f, 359.12f)
                quadTo(554f, 370f, 561.08f, 377f)
                quadTo(568.17f, 384f, 579f, 384f)
                lineTo(752f, 384f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _ChromeReaderMode!!
    }

@Suppress("ObjectPropertyName")
private var _ChromeReaderMode: ImageVector? = null
