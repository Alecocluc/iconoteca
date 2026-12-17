package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AndroidCell4Bar: ImageVector
    get() {
        if (_AndroidCell4Bar != null) {
            return _AndroidCell4Bar!!
        }
        _AndroidCell4Bar = ImageVector.Builder(
            name = "AndroidCell4Bar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(60f, 800f)
                lineTo(60f, 492f)
                lineTo(160f, 492f)
                lineTo(160f, 800f)
                lineTo(60f, 800f)
                close()
                moveTo(307f, 800f)
                lineTo(307f, 389f)
                lineTo(407f, 389f)
                lineTo(407f, 800f)
                lineTo(307f, 800f)
                close()
                moveTo(553f, 800f)
                lineTo(553f, 285f)
                lineTo(653f, 285f)
                lineTo(653f, 800f)
                lineTo(553f, 800f)
                close()
                moveTo(800f, 800f)
                lineTo(800f, 161f)
                lineTo(900f, 161f)
                lineTo(900f, 800f)
                lineTo(800f, 800f)
                close()
            }
        }.build()
        return _AndroidCell4Bar!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidCell4Bar: ImageVector? = null
