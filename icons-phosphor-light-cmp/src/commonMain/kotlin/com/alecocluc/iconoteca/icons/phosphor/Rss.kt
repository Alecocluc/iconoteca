package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Rss: ImageVector
    get() {
        if (_Rss != null) {
            return _Rss!!
        }
        _Rss = ImageVector.Builder(
            name = "Rss",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(97.5f, 158.5f)
                arcTo(69.54f, 69.54f, 0f, false, true, 118f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcToRelative(58f, 58f, 0f, false, false, -58f, -58f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                arcTo(69.54f, 69.54f, 0f, false, true, 97.5f, 158.5f)
                close()
                moveTo(48f, 90f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcTo(106f, 106f, 0f, false, true, 154f, 208f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcTo(118f, 118f, 0f, false, false, 48f, 90f)
                close()
                moveToRelative(117.38f, 0.62f)
                arcTo(164.92f, 164.92f, 0f, false, false, 48f, 42f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcTo(153f, 153f, 0f, false, true, 156.89f, 99.11f)
                arcTo(153f, 153f, 0f, false, true, 202f, 208f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcTo(164.92f, 164.92f, 0f, false, false, 165.38f, 90.62f)
                close()
                moveTo(52f, 194f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 52f, 194f)
                close()
            }
        }.build()
        return _Rss!!
    }

@Suppress("ObjectPropertyName")
private var _Rss: ImageVector? = null
