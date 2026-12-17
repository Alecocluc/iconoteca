package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FlagBanner: ImageVector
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
                moveTo(227.38f, 53.86f)
                arcTo(4f, 4f, 0f, false, false, 224f, 52f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -2.7f, 7f)
                lineToRelative(45f, 41.29f)
                lineTo(29.06f, 149.29f)
                arcTo(4f, 4f, 0f, false, false, 32f, 156f)
                horizontalLineTo(172f)
                lineToRelative(-31.56f, 66.28f)
                arcToRelative(4f, 4f, 0f, false, false, 1.89f, 5.33f)
                arcTo(3.92f, 3.92f, 0f, false, false, 144f, 228f)
                arcToRelative(4f, 4f, 0f, false, false, 3.61f, -2.28f)
                lineToRelative(80f, -168f)
                arcTo(4f, 4f, 0f, false, false, 227.38f, 53.86f)
                close()
                moveTo(175.76f, 148f)
                horizontalLineTo(41.14f)
                lineToRelative(41.8f, -45.29f)
                arcToRelative(4f, 4f, 0f, false, false, -0.24f, -5.66f)
                lineTo(42.28f, 60f)
                horizontalLineTo(217.67f)
                close()
            }
        }.build()
        return _FlagBanner!!
    }

@Suppress("ObjectPropertyName")
private var _FlagBanner: ImageVector? = null
