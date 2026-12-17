package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UserCircleGear: ImageVector
    get() {
        if (_UserCircleGear != null) {
            return _UserCircleGear!!
        }
        _UserCircleGear = ImageVector.Builder(
            name = "UserCircleGear",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(169.57f, 46.11f)
                arcToRelative(12f, 12f, 0f, false, true, 15.12f, -7.7f)
                lineTo(188f, 39.48f)
                verticalLineTo(36f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(3.48f)
                lineToRelative(3.31f, -1.07f)
                arcToRelative(12f, 12f, 0f, true, true, 7.42f, 22.82f)
                lineToRelative(-3.31f, 1.08f)
                lineToRelative(2f, 2.82f)
                arcToRelative(12f, 12f, 0f, true, true, -19.41f, 14.1f)
                lineTo(200f, 76.42f)
                lineTo(198f, 79.23f)
                arcToRelative(12f, 12f, 0f, true, true, -19.41f, -14.1f)
                lineToRelative(2f, -2.82f)
                lineToRelative(-3.31f, -1.08f)
                arcTo(12f, 12f, 0f, false, true, 169.57f, 46.11f)
                close()
                moveTo(236f, 128f)
                arcTo(108f, 108f, 0f, true, true, 128f, 20f)
                arcToRelative(109.19f, 109.19f, 0f, false, true, 18f, 1.49f)
                arcToRelative(12f, 12f, 0f, false, true, -4f, 23.67f)
                arcTo(85f, 85f, 0f, false, false, 128f, 44f)
                arcTo(83.94f, 83.94f, 0f, false, false, 62.05f, 179.94f)
                arcToRelative(83.48f, 83.48f, 0f, false, true, 29f, -23.42f)
                arcToRelative(52f, 52f, 0f, true, true, 74f, 0f)
                arcToRelative(83.48f, 83.48f, 0f, false, true, 29f, 23.42f)
                arcTo(83.57f, 83.57f, 0f, false, false, 212f, 128f)
                arcToRelative(85.2f, 85.2f, 0f, false, false, -1.16f, -14f)
                arcToRelative(12f, 12f, 0f, false, true, 23.67f, -4f)
                arcTo(109f, 109f, 0f, false, true, 236f, 128f)
                close()
                moveTo(128f, 148f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 128f, 148f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(83.53f, 83.53f, 0f, false, false, 48.43f, -15.43f)
                arcToRelative(60f, 60f, 0f, false, false, -96.86f, 0f)
                arcTo(83.53f, 83.53f, 0f, false, false, 128f, 212f)
                close()
            }
        }.build()
        return _UserCircleGear!!
    }

@Suppress("ObjectPropertyName")
private var _UserCircleGear: ImageVector? = null
