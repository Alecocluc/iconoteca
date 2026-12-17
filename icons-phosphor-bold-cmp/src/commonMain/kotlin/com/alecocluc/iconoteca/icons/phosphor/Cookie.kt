package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Cookie: ImageVector
    get() {
        if (_Cookie != null) {
            return _Cookie!!
        }
        _Cookie = ImageVector.Builder(
            name = "Cookie",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(167.31f, 160.69f)
                arcToRelative(16f, 16f, 0f, true, true, -22.62f, 0f)
                arcTo(16f, 16f, 0f, false, true, 167.31f, 160.69f)
                close()
                moveToRelative(-86.62f, -8f)
                arcToRelative(16f, 16f, 0f, true, false, 22.62f, 0f)
                arcTo(16f, 16f, 0f, false, false, 80.69f, 152.69f)
                close()
                moveToRelative(14.62f, -33.38f)
                arcToRelative(16f, 16f, 0f, true, false, -22.62f, 0f)
                arcTo(16f, 16f, 0f, false, false, 95.31f, 119.31f)
                close()
                moveToRelative(48f, -6.62f)
                arcToRelative(16f, 16f, 0f, true, false, 0f, 22.62f)
                arcTo(16f, 16f, 0f, false, false, 143.31f, 112.69f)
                close()
                moveTo(236f, 128f)
                arcTo(108f, 108f, 0f, true, true, 128f, 20f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                arcTo(12f, 12f, 0f, false, true, 236f, 128f)
                close()
                moveToRelative(-24.67f, 10.65f)
                arcTo(60.17f, 60.17f, 0f, false, true, 165f, 91f)
                arcToRelative(60.17f, 60.17f, 0f, false, true, -47.66f, -46.32f)
                arcToRelative(84f, 84f, 0f, true, false, 94f, 94f)
                close()
            }
        }.build()
        return _Cookie!!
    }

@Suppress("ObjectPropertyName")
private var _Cookie: ImageVector? = null
