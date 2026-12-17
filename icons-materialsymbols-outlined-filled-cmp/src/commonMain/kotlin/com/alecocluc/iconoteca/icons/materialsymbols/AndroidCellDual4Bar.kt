package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AndroidCellDual4Bar: ImageVector
    get() {
        if (_AndroidCellDual4Bar != null) {
            return _AndroidCellDual4Bar!!
        }
        _AndroidCellDual4Bar = ImageVector.Builder(
            name = "AndroidCellDual4Bar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(60f, 576f)
                lineTo(60f, 392f)
                lineTo(160f, 392f)
                lineTo(160f, 576f)
                lineTo(60f, 576f)
                close()
                moveTo(307f, 576f)
                lineTo(307f, 329f)
                lineTo(407f, 329f)
                lineTo(407f, 576f)
                lineTo(307f, 576f)
                close()
                moveTo(553f, 576f)
                lineTo(553f, 245f)
                lineTo(653f, 245f)
                lineTo(653f, 576f)
                lineTo(553f, 576f)
                close()
                moveTo(800f, 576f)
                lineTo(800f, 161f)
                lineTo(900f, 161f)
                lineTo(900f, 576f)
                lineTo(800f, 576f)
                close()
                moveTo(60f, 800f)
                lineTo(60f, 636f)
                lineTo(160f, 636f)
                lineTo(160f, 800f)
                lineTo(60f, 800f)
                close()
                moveTo(307f, 800f)
                lineTo(307f, 636f)
                lineTo(407f, 636f)
                lineTo(407f, 800f)
                lineTo(307f, 800f)
                close()
                moveTo(553f, 800f)
                lineTo(553f, 636f)
                lineTo(653f, 636f)
                lineTo(653f, 800f)
                lineTo(553f, 800f)
                close()
                moveTo(800f, 800f)
                lineTo(800f, 636f)
                lineTo(900f, 636f)
                lineTo(900f, 800f)
                lineTo(800f, 800f)
                close()
            }
        }.build()
        return _AndroidCellDual4Bar!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidCellDual4Bar: ImageVector? = null
