package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Pixelfed: ImageVector
    get() {
        if (_Pixelfed != null) {
            return _Pixelfed!!
        }
        _Pixelfed = ImageVector.Builder(
            name = "Pixelfed",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, 512f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, -512f)
                close()
                moveTo(235.7f, 311.9f)
                lineToRelative(47f, 0f)
                curveToRelative(44.2f, 0f, 80.1f, -34.9f, 80.1f, -78f)
                reflectiveCurveToRelative(-35.9f, -78f, -80.1f, -78f)
                lineToRelative(-67.8f, 0f)
                curveToRelative(-25.5f, 0f, -46.2f, 20.1f, -46.2f, 45f)
                lineToRelative(0f, 175.1f)
                lineToRelative(67f, -64.1f)
                close()
            }
        }.build()
        return _Pixelfed!!
    }

@Suppress("ObjectPropertyName")
private var _Pixelfed: ImageVector? = null
