package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Store: ImageVector
    get() {
        if (_Store != null) {
            return _Store!!
        }
        _Store = ImageVector.Builder(
            name = "Store",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(165f, 227f)
                lineTo(165f, 167f)
                lineTo(797f, 167f)
                lineTo(797f, 227f)
                lineTo(165f, 227f)
                close()
                moveTo(170f, 794f)
                lineTo(170f, 549f)
                lineTo(121f, 549f)
                lineTo(121f, 489f)
                lineTo(165f, 287f)
                lineTo(796f, 287f)
                lineTo(840f, 489f)
                lineTo(840f, 549f)
                lineTo(791f, 549f)
                lineTo(791f, 794f)
                lineTo(731f, 794f)
                lineTo(731f, 549f)
                lineTo(552f, 549f)
                lineTo(552f, 794f)
                lineTo(170f, 794f)
                close()
                moveTo(230f, 734f)
                lineTo(492f, 734f)
                lineTo(492f, 549f)
                lineTo(230f, 549f)
                lineTo(230f, 734f)
                close()
            }
        }.build()
        return _Store!!
    }

@Suppress("ObjectPropertyName")
private var _Store: ImageVector? = null
