package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Key: ImageVector
    get() {
        if (_Key != null) {
            return _Key!!
        }
        _Key = ImageVector.Builder(
            name = "Key",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 12f)
                arcTo(84.05f, 84.05f, 0f, false, false, 79.38f, 119.65f)
                lineTo(23.51f, 175.51f)
                arcTo(12f, 12f, 0f, false, false, 20f, 184f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(212f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(188f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 8.49f, -3.51f)
                lineToRelative(7.86f, -7.87f)
                arcTo(84f, 84f, 0f, true, false, 160f, 12f)
                close()
                moveToRelative(0f, 144f)
                arcToRelative(59.58f, 59.58f, 0f, false, true, -22.1f, -4.2f)
                arcToRelative(12f, 12f, 0f, false, false, -13.22f, 2.55f)
                lineTo(115f, 164f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(12f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(12f)
                horizontalLineTo(44f)
                verticalLineTo(189f)
                lineToRelative(57.65f, -57.65f)
                arcToRelative(12f, 12f, 0f, false, false, 2.55f, -13.21f)
                arcTo(60f, 60f, 0f, true, true, 160f, 156f)
                close()
                moveToRelative(36f, -80f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 196f, 76f)
                close()
            }
        }.build()
        return _Key!!
    }

@Suppress("ObjectPropertyName")
private var _Key: ImageVector? = null
