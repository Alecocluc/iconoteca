package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Description: ImageVector
    get() {
        if (_Description != null) {
            return _Description!!
        }
        _Description = ImageVector.Builder(
            name = "Description",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(319f, 710f)
                lineTo(641f, 710f)
                lineTo(641f, 650f)
                lineTo(319f, 650f)
                lineTo(319f, 710f)
                close()
                moveTo(319f, 540f)
                lineTo(641f, 540f)
                lineTo(641f, 480f)
                lineTo(319f, 480f)
                lineTo(319f, 540f)
                close()
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(581f, 80f)
                lineTo(800f, 299f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(551f, 326f)
                lineTo(551f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 326f)
                lineTo(551f, 326f)
                close()
                moveTo(220f, 140f)
                lineTo(220f, 326f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(220f, 140f)
                close()
            }
        }.build()
        return _Description!!
    }

@Suppress("ObjectPropertyName")
private var _Description: ImageVector? = null
