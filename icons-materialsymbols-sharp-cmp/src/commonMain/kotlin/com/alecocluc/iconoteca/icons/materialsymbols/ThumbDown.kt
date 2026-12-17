package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ThumbDown: ImageVector
    get() {
        if (_ThumbDown != null) {
            return _ThumbDown!!
        }
        _ThumbDown = ImageVector.Builder(
            name = "ThumbDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(45f, 632f)
                lineTo(45f, 461f)
                lineTo(193f, 120f)
                lineTo(688f, 120f)
                lineTo(688f, 632f)
                lineTo(410f, 920f)
                lineTo(352f, 874f)
                lineTo(404f, 632f)
                lineTo(45f, 632f)
                close()
                moveTo(628f, 180f)
                lineTo(231f, 180f)
                lineTo(105f, 479f)
                lineTo(105f, 572f)
                lineTo(478f, 572f)
                lineTo(425f, 821f)
                lineTo(628f, 607f)
                lineTo(628f, 180f)
                close()
                moveTo(628f, 607f)
                lineTo(628f, 180f)
                lineTo(628f, 607f)
                close()
                moveTo(688f, 632f)
                lineTo(688f, 572f)
                lineTo(821f, 572f)
                lineTo(821f, 180f)
                lineTo(688f, 180f)
                lineTo(688f, 120f)
                lineTo(881f, 120f)
                lineTo(881f, 632f)
                lineTo(688f, 632f)
                close()
            }
        }.build()
        return _ThumbDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbDown: ImageVector? = null
