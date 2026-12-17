package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Ribbon16: ImageVector
    get() {
        if (_Ribbon16 != null) {
            return _Ribbon16!!
        }
        _Ribbon16 = ImageVector.Builder(
            name = "Ribbon16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF163697), 1f to Color(0xFF29C3FF), center = Offset(8f, 8.87f), radius = 8.3572f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 14.5f)
                verticalLineTo(9.7f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, 6f, 0f)
                verticalLineToRelative(4.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0.43f)
                lineTo(8f, 13.58f)
                lineToRelative(-2.24f, 1.35f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 14.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.77f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(-18.604f, -34.003f), radius = 55.8175f, tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 1f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcTo(5f, 5f, 0f, false, false, 8f, 1f)
                close()
            }
        }.build()
        return _Ribbon16!!
    }

@Suppress("ObjectPropertyName")
private var _Ribbon16: ImageVector? = null
