package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FlagBanner: ImageVector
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
                moveTo(229.07f, 52.8f)
                arcTo(6f, 6f, 0f, false, false, 224f, 50f)
                horizontalLineTo(32f)
                arcTo(6f, 6f, 0f, false, false, 28f, 60.42f)
                lineToRelative(43.56f, 39.93f)
                lineTo(27.59f, 147.93f)
                arcTo(6f, 6f, 0f, false, false, 32f, 158f)
                horizontalLineTo(168.78f)
                lineToRelative(-30.2f, 63.42f)
                arcToRelative(6f, 6f, 0f, false, false, 10.84f, 5.16f)
                lineToRelative(80f, -168f)
                arcTo(6f, 6f, 0f, false, false, 229.07f, 52.8f)
                close()
                moveTo(174.5f, 146f)
                horizontalLineTo(45.7f)
                lineToRelative(38.71f, -41.93f)
                arcToRelative(6f, 6f, 0f, false, false, -0.36f, -8.49f)
                lineTo(47.43f, 62f)
                horizontalLineTo(214.5f)
                close()
            }
        }.build()
        return _FlagBanner!!
    }

@Suppress("ObjectPropertyName")
private var _FlagBanner: ImageVector? = null
