package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FlagBanner: ImageVector
    get() {
        if (_FlagBanner != null) {
            return _FlagBanner!!
        }
        _FlagBanner = ImageVector.Builder(
            name = "FlagBanner",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.15f, 49.59f)
                arcTo(12f, 12f, 0f, false, false, 224f, 44f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -8.11f, 20.85f)
                lineTo(63f, 100.71f)
                lineTo(23.18f, 143.86f)
                arcTo(12f, 12f, 0f, false, false, 32f, 164f)
                horizontalLineTo(159.28f)
                lineToRelative(-26.11f, 54.84f)
                arcToRelative(12f, 12f, 0f, true, false, 21.66f, 10.32f)
                lineToRelative(80f, -168f)
                arcTo(12f, 12f, 0f, false, false, 234.15f, 49.59f)
                close()
                moveTo(170.71f, 140f)
                horizontalLineTo(59.41f)
                lineToRelative(29.41f, -31.86f)
                arcToRelative(12f, 12f, 0f, false, false, -0.71f, -17f)
                lineTo(62.85f, 68f)
                horizontalLineTo(205f)
                close()
            }
        }.build()
        return _FlagBanner!!
    }

@Suppress("ObjectPropertyName")
private var _FlagBanner: ImageVector? = null
