package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Key: ImageVector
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
                moveTo(160f, 16f)
                arcTo(80.07f, 80.07f, 0f, false, false, 83.91f, 120.78f)
                lineTo(26.34f, 178.34f)
                arcTo(8f, 8f, 0f, false, false, 24f, 184f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(208f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(184f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -2.34f)
                lineToRelative(9.56f, -9.57f)
                arcTo(80f, 80f, 0f, true, false, 160f, 16f)
                close()
                moveToRelative(20f, 76f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 180f, 92f)
                close()
            }
        }.build()
        return _Key!!
    }

@Suppress("ObjectPropertyName")
private var _Key: ImageVector? = null
