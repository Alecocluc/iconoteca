package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Gitee: ImageVector
    get() {
        if (_Gitee != null) {
            return _Gitee!!
        }
        _Gitee = ImageVector.Builder(
            name = "Gitee",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, 512f)
                close()
                moveTo(385.6f, 113.8f)
                lineToRelative(0f, 0f)
                lineToRelative(-177f, 0f)
                curveToRelative(-52.4f, 0f, -94.8f, 42.4f, -94.8f, 94.8f)
                lineToRelative(0f, 177f)
                curveToRelative(0f, 7f, 5.7f, 12.6f, 12.6f, 12.6f)
                lineToRelative(186.5f, 0f)
                curveToRelative(47.1f, 0f, 85.3f, -38.2f, 85.3f, -85.3f)
                lineToRelative(0f, -72.7f)
                curveToRelative(0f, -7f, -5.7f, -12.6f, -12.6f, -12.6f)
                lineToRelative(-145.4f, 0f)
                curveToRelative(-7f, 0f, -12.6f, 5.7f, -12.6f, 12.6f)
                lineToRelative(0f, 31.6f)
                curveToRelative(0f, 6.6f, 5.1f, 12.1f, 11.6f, 12.6f)
                lineToRelative(1f, 0f)
                lineToRelative(88.5f, 0f)
                curveToRelative(6.6f, 0f, 12.1f, 5.1f, 12.6f, 11.6f)
                lineToRelative(0f, 1f)
                lineToRelative(0f, 6.3f)
                curveToRelative(0f, 20.9f, -17f, 37.9f, -37.9f, 37.9f)
                lineToRelative(-120.1f, 0f)
                curveToRelative(-7f, 0f, -12.6f, -5.7f, -12.6f, -12.6f)
                lineToRelative(0f, -120.1f)
                curveToRelative(0f, -20.4f, 16.1f, -37.1f, 36.4f, -37.9f)
                lineToRelative(1.6f, 0f)
                lineToRelative(177f, 0f)
                curveToRelative(7f, 0f, 12.6f, -5.7f, 12.6f, -12.6f)
                lineToRelative(0f, -31.6f)
                curveToRelative(0f, -7f, -5.6f, -12.6f, -12.6f, -12.6f)
                close()
            }
        }.build()
        return _Gitee!!
    }

@Suppress("ObjectPropertyName")
private var _Gitee: ImageVector? = null
