package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CloudArrowDown: ImageVector
    get() {
        if (_CloudArrowDown != null) {
            return _CloudArrowDown!!
        }
        _CloudArrowDown = ImageVector.Builder(
            name = "CloudArrowDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 128f)
                arcToRelative(83.28f, 83.28f, 0f, false, true, -16.8f, 50.4f)
                arcToRelative(4f, 4f, 0f, true, true, -6.4f, -4.8f)
                arcTo(76f, 76f, 0f, true, false, 84f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcToRelative(83.45f, 83.45f, 0f, false, true, 4.57f, -27.27f)
                arcTo(52f, 52f, 0f, true, false, 72f, 204f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(72f)
                arcTo(60f, 60f, 0f, true, true, 83.61f, 93.13f)
                arcTo(84f, 84f, 0f, false, true, 244f, 128f)
                close()
                moveToRelative(-62.83f, 45.17f)
                lineTo(156f, 198.34f)
                verticalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(70.34f)
                lineToRelative(-25.17f, -25.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineToRelative(32f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                close()
            }
        }.build()
        return _CloudArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowDown: ImageVector? = null
