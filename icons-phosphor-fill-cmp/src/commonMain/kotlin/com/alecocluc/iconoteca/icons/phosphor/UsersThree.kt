package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.UsersThree: ImageVector
    get() {
        if (_UsersThree != null) {
            return _UsersThree!!
        }
        _UsersThree = ImageVector.Builder(
            name = "UsersThree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64.12f, 147.8f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4.2f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, -7.8f, -6.17f)
                arcToRelative(8.35f, 8.35f, 0f, false, true, 1.62f, -6.93f)
                arcTo(67.79f, 67.79f, 0f, false, true, 37f, 117.51f)
                arcToRelative(40f, 40f, 0f, true, true, 66.46f, -35.8f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, -2.27f, 4.18f)
                arcTo(64.08f, 64.08f, 0f, false, false, 64f, 144f)
                curveTo(64f, 145.28f, 64f, 146.54f, 64.12f, 147.8f)
                close()
                moveToRelative(182f, -8.91f)
                arcTo(67.76f, 67.76f, 0f, false, false, 219f, 117.51f)
                arcToRelative(40f, 40f, 0f, true, false, -66.46f, -35.8f)
                arcToRelative(3.94f, 3.94f, 0f, false, false, 2.27f, 4.18f)
                arcTo(64.08f, 64.08f, 0f, false, true, 192f, 144f)
                curveToRelative(0f, 1.28f, 0f, 2.54f, -0.12f, 3.8f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4.2f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 7.8f, -6.17f)
                arcTo(8.33f, 8.33f, 0f, false, false, 246.17f, 138.89f)
                close()
                moveToRelative(-89f, 43.18f)
                arcToRelative(48f, 48f, 0f, true, false, -58.37f, 0f)
                arcTo(72.13f, 72.13f, 0f, false, false, 65.07f, 212f)
                arcTo(8f, 8f, 0f, false, false, 72f, 224f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 6.93f, -12f)
                arcTo(72.15f, 72.15f, 0f, false, false, 157.19f, 182.07f)
                close()
            }
        }.build()
        return _UsersThree!!
    }

@Suppress("ObjectPropertyName")
private var _UsersThree: ImageVector? = null
