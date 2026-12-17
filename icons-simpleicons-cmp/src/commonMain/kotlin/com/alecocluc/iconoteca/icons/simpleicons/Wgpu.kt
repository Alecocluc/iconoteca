package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wgpu: ImageVector
    get() {
        if (_Wgpu != null) {
            return _Wgpu!!
        }
        _Wgpu = ImageVector.Builder(
            name = "Wgpu",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.9999f, 2.0001f)
                lineTo(0f, 22f)
                horizontalLineToRelative(8.0001f)
                lineTo(12f, 15.0002f)
                lineToRelative(3.9999f, 6.9997f)
                horizontalLineTo(24f)
                lineTo(20.0001f, 2f)
                lineToRelative(-5.0003f, 8f)
                lineTo(12f, 6f)
                lineTo(9.0002f, 9.9999f)
                close()
            }
        }.build()
        return _Wgpu!!
    }

@Suppress("ObjectPropertyName")
private var _Wgpu: ImageVector? = null
