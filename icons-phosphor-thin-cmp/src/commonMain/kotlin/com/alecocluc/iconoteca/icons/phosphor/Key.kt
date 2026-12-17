package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Key: ImageVector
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
                moveTo(160f, 20f)
                arcTo(76f, 76f, 0f, false, false, 88.51f, 121.84f)
                lineTo(29.17f, 181.17f)
                arcTo(4f, 4f, 0f, false, false, 28f, 184f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(204f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(180f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 2.83f, -1.17f)
                lineToRelative(11.33f, -11.34f)
                arcTo(76f, 76f, 0f, true, false, 160f, 20f)
                close()
                moveToRelative(0f, 144f)
                arcToRelative(67.52f, 67.52f, 0f, false, true, -25.21f, -4.83f)
                arcToRelative(4f, 4f, 0f, false, false, -4.45f, 0.83f)
                lineToRelative(-12f, 12f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(20f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(20f)
                horizontalLineTo(36f)
                verticalLineTo(185.66f)
                lineToRelative(60f, -60f)
                arcToRelative(4f, 4f, 0f, false, false, 0.83f, -4.45f)
                arcTo(68f, 68f, 0f, true, true, 160f, 164f)
                close()
                moveToRelative(28f, -88f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 188f, 76f)
                close()
            }
        }.build()
        return _Key!!
    }

@Suppress("ObjectPropertyName")
private var _Key: ImageVector? = null
