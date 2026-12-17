package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Key: ImageVector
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
                moveTo(160f, 18f)
                arcTo(78.05f, 78.05f, 0f, false, false, 86.2f, 121.31f)
                lineTo(27.76f, 179.76f)
                arcTo(6f, 6f, 0f, false, false, 26f, 184f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(206f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(182f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 4.24f, -1.76f)
                lineToRelative(10.45f, -10.44f)
                arcTo(78f, 78f, 0f, true, false, 160f, 18f)
                close()
                moveToRelative(0f, 144f)
                arcToRelative(65.63f, 65.63f, 0f, false, true, -24.43f, -4.67f)
                arcToRelative(6f, 6f, 0f, false, false, -6.64f, 1.26f)
                lineTo(117.51f, 170f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(18f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(18f)
                horizontalLineTo(38f)
                verticalLineTo(186.49f)
                lineToRelative(59.41f, -59.42f)
                arcToRelative(6f, 6f, 0f, false, false, 1.26f, -6.64f)
                arcTo(66f, 66f, 0f, true, true, 160f, 162f)
                close()
                moveToRelative(30f, -86f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 190f, 76f)
                close()
            }
        }.build()
        return _Key!!
    }

@Suppress("ObjectPropertyName")
private var _Key: ImageVector? = null
