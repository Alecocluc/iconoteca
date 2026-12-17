package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SmartDisplay: ImageVector
    get() {
        if (_SmartDisplay != null) {
            return _SmartDisplay!!
        }
        _SmartDisplay = ImageVector.Builder(
            name = "SmartDisplay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(415f, 632f)
                lineTo(633f, 491f)
                quadTo(640f, 486.5f, 640f, 478.25f)
                quadTo(640f, 470f, 633f, 465f)
                lineTo(415f, 324f)
                quadTo(407f, 319f, 399.5f, 323.5f)
                quadTo(392f, 328f, 392f, 337f)
                lineTo(392f, 619f)
                quadTo(392f, 628f, 399.5f, 632.5f)
                quadTo(407f, 637f, 415f, 632f)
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
        return _SmartDisplay!!
    }

@Suppress("ObjectPropertyName")
private var _SmartDisplay: ImageVector? = null
