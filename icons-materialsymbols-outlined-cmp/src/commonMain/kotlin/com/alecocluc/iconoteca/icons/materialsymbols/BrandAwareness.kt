package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BrandAwareness: ImageVector
    get() {
        if (_BrandAwareness != null) {
            return _BrandAwareness!!
        }
        _BrandAwareness = ImageVector.Builder(
            name = "BrandAwareness",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(655f, 508f)
                lineTo(655f, 448f)
                lineTo(800f, 448f)
                lineTo(800f, 508f)
                lineTo(655f, 508f)
                close()
                moveTo(688f, 800f)
                lineTo(569f, 712f)
                lineTo(603f, 665f)
                lineTo(722f, 753f)
                lineTo(688f, 800f)
                close()
                moveTo(603f, 295f)
                lineTo(569f, 248f)
                lineTo(688f, 160f)
                lineTo(722f, 207f)
                lineTo(603f, 295f)
                close()
                moveTo(120f, 599f)
                lineTo(120f, 359f)
                lineTo(280f, 359f)
                lineTo(480f, 159f)
                lineTo(480f, 799f)
                lineTo(280f, 599f)
                lineTo(120f, 599f)
                close()
                moveTo(420f, 311f)
                lineTo(307f, 419f)
                lineTo(180f, 419f)
                lineTo(180f, 539f)
                lineTo(307f, 539f)
                lineTo(420f, 648f)
                lineTo(420f, 311f)
                close()
                moveTo(326f, 479f)
                close()
            }
        }.build()
        return _BrandAwareness!!
    }

@Suppress("ObjectPropertyName")
private var _BrandAwareness: ImageVector? = null
