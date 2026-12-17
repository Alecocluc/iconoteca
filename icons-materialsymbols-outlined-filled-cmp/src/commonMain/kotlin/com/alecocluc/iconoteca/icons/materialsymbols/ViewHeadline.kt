package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ViewHeadline: ImageVector
    get() {
        if (_ViewHeadline != null) {
            return _ViewHeadline!!
        }
        _ViewHeadline = ImageVector.Builder(
            name = "ViewHeadline",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 588f)
                lineTo(160f, 528f)
                lineTo(800f, 528f)
                lineTo(800f, 588f)
                lineTo(160f, 588f)
                close()
                moveTo(160f, 748f)
                lineTo(160f, 688f)
                lineTo(800f, 688f)
                lineTo(800f, 748f)
                lineTo(160f, 748f)
                close()
                moveTo(160f, 432f)
                lineTo(160f, 372f)
                lineTo(800f, 372f)
                lineTo(800f, 432f)
                lineTo(160f, 432f)
                close()
                moveTo(160f, 272f)
                lineTo(160f, 212f)
                lineTo(800f, 212f)
                lineTo(800f, 272f)
                lineTo(160f, 272f)
                close()
            }
        }.build()
        return _ViewHeadline!!
    }

@Suppress("ObjectPropertyName")
private var _ViewHeadline: ImageVector? = null
