package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Elementor: ImageVector
    get() {
        if (_Elementor != null) {
            return _Elementor!!
        }
        _Elementor = ImageVector.Builder(
            name = "Elementor",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.5f, 256f)
                curveToRelative(0f, 141f, 113.6f, 255f, 254.6f, 255f)
                curveToRelative(142f, 0f, 256f, -114f, 256f, -255f)
                curveToRelative(0f, -140f, -114f, -253.9f, -256f, -253.9f)
                curveToRelative(-141f, 0f, -254.6f, 113.9f, -254.6f, 253.9f)
                close()
                moveTo(192.1f, 150f)
                lineToRelative(0f, 213f)
                lineToRelative(-43f, 0f)
                lineToRelative(0f, -213f)
                lineToRelative(43f, 0f)
                close()
                moveToRelative(42f, 0f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, 43f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -43f)
                close()
                moveToRelative(128f, 85f)
                lineToRelative(0f, 43f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -43f)
                lineToRelative(128f, 0f)
                close()
                moveToRelative(-128f, 85f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, 43f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -43f)
                close()
            }
        }.build()
        return _Elementor!!
    }

@Suppress("ObjectPropertyName")
private var _Elementor: ImageVector? = null
