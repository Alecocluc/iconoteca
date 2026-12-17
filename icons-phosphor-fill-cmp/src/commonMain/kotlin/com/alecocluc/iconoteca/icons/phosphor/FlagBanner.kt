package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FlagBanner: ImageVector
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
                moveTo(231.22f, 59.44f)
                lineToRelative(-80f, 168f)
                arcToRelative(8f, 8f, 0f, true, true, -14.44f, -6.88f)
                lineTo(165.62f, 160f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -5.88f, -13.43f)
                lineToRelative(42.56f, -46.1f)
                lineTo(26.59f, 61.9f)
                arcTo(8f, 8f, 0f, false, true, 32f, 48f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, true, 7.22f, 11.44f)
                close()
            }
        }.build()
        return _FlagBanner!!
    }

@Suppress("ObjectPropertyName")
private var _FlagBanner: ImageVector? = null
