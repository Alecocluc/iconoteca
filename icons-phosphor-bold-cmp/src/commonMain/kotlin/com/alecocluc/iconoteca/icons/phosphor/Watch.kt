package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Watch: ImageVector
    get() {
        if (_Watch != null) {
            return _Watch!!
        }
        _Watch = ImageVector.Builder(
            name = "Watch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 128f)
                arcToRelative(79.85f, 79.85f, 0f, false, false, -27.95f, -60.68f)
                lineTo(173f, 28.43f)
                arcTo(20f, 20f, 0f, false, false, 153.32f, 12f)
                horizontalLineTo(102.68f)
                arcTo(20f, 20f, 0f, false, false, 83f, 28.43f)
                lineTo(76f, 67.32f)
                arcToRelative(79.84f, 79.84f, 0f, false, false, 0f, 121.36f)
                lineToRelative(7f, 38.89f)
                arcTo(20f, 20f, 0f, false, false, 102.68f, 244f)
                horizontalLineToRelative(50.64f)
                arcTo(20f, 20f, 0f, false, false, 173f, 227.57f)
                lineToRelative(7.05f, -38.89f)
                arcTo(79.85f, 79.85f, 0f, false, false, 208f, 128f)
                close()
                moveTo(106f, 36f)
                horizontalLineToRelative(44f)
                lineToRelative(2.9f, 16f)
                arcToRelative(79.76f, 79.76f, 0f, false, false, -49.76f, 0f)
                close()
                moveToRelative(44f, 184f)
                horizontalLineTo(106f)
                lineToRelative(-2.9f, -16f)
                arcToRelative(79.76f, 79.76f, 0f, false, false, 49.76f, 0f)
                close()
                moveToRelative(-22f, -36f)
                arcToRelative(56f, 56f, 0f, true, true, 56f, -56f)
                arcTo(56.06f, 56.06f, 0f, false, true, 128f, 184f)
                close()
                moveToRelative(40f, -56f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                arcTo(12f, 12f, 0f, false, true, 168f, 128f)
                close()
            }
        }.build()
        return _Watch!!
    }

@Suppress("ObjectPropertyName")
private var _Watch: ImageVector? = null
