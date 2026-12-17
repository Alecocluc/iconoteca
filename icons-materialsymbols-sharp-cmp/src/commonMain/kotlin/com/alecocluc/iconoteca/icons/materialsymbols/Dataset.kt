package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Dataset: ImageVector
    get() {
        if (_Dataset != null) {
            return _Dataset!!
        }
        _Dataset = ImageVector.Builder(
            name = "Dataset",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(290f, 430f)
                lineTo(430f, 430f)
                lineTo(430f, 290f)
                lineTo(290f, 290f)
                lineTo(290f, 430f)
                close()
                moveTo(530f, 430f)
                lineTo(670f, 430f)
                lineTo(670f, 290f)
                lineTo(530f, 290f)
                lineTo(530f, 430f)
                close()
                moveTo(290f, 670f)
                lineTo(430f, 670f)
                lineTo(430f, 530f)
                lineTo(290f, 530f)
                lineTo(290f, 670f)
                close()
                moveTo(530f, 670f)
                lineTo(670f, 670f)
                lineTo(670f, 530f)
                lineTo(530f, 530f)
                lineTo(530f, 670f)
                close()
            }
        }.build()
        return _Dataset!!
    }

@Suppress("ObjectPropertyName")
private var _Dataset: ImageVector? = null
