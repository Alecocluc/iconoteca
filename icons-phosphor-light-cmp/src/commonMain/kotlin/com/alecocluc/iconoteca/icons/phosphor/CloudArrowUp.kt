package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CloudArrowUp: ImageVector
    get() {
        if (_CloudArrowUp != null) {
            return _CloudArrowUp!!
        }
        _CloudArrowUp = ImageVector.Builder(
            name = "CloudArrowUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 128f)
                arcToRelative(85.27f, 85.27f, 0f, false, true, -17.2f, 51.6f)
                arcToRelative(6f, 6f, 0f, true, true, -9.6f, -7.2f)
                arcTo(74f, 74f, 0f, true, false, 86f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcToRelative(85.54f, 85.54f, 0f, false, true, 3.91f, -25.64f)
                arcTo(50.68f, 50.68f, 0f, false, false, 72f, 102f)
                arcToRelative(50f, 50f, 0f, false, false, 0f, 100f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(72f)
                arcTo(62f, 62f, 0f, true, true, 82.43f, 90.88f)
                arcTo(86f, 86f, 0f, false, true, 246f, 128f)
                close()
                moveToRelative(-89.76f, -4.24f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 8.48f)
                lineTo(146f, 142.49f)
                verticalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(142.49f)
                lineToRelative(21.76f, 21.75f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
            }
        }.build()
        return _CloudArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowUp: ImageVector? = null
