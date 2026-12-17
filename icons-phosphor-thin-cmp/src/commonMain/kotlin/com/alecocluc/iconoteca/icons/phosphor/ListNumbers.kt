package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ListNumbers: ImageVector
    get() {
        if (_ListNumbers != null) {
            return _ListNumbers!!
        }
        _ListNumbers = ImageVector.Builder(
            name = "ListNumbers",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(216f)
                arcTo(4f, 4f, 0f, false, true, 220f, 128f)
                close()
                moveTo(104f, 68f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveTo(216f, 188f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(41.79f, 51.58f)
                lineTo(52f, 46.47f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -5.79f, -3.58f)
                lineToRelative(-16f, 8f)
                arcToRelative(4f, 4f, 0f, true, false, 3.58f, 7.16f)
                close()
                moveTo(72f, 204f)
                horizontalLineTo(48f)
                lineToRelative(23.85f, -31.92f)
                arcToRelative(19.54f, 19.54f, 0f, false, false, 4f, -14.8f)
                arcToRelative(19.76f, 19.76f, 0f, false, false, -8f, -13.28f)
                arcToRelative(20.84f, 20.84f, 0f, false, false, -28.59f, 3.92f)
                arcToRelative(19.85f, 19.85f, 0f, false, false, -3f, 5.38f)
                arcTo(4f, 4f, 0f, false, false, 43.76f, 156f)
                arcToRelative(12.1f, 12.1f, 0f, false, true, 1.78f, -3.22f)
                arcToRelative(12.78f, 12.78f, 0f, false, true, 17.54f, -2.37f)
                arcToRelative(11.85f, 11.85f, 0f, false, true, 4.81f, 7.94f)
                arcToRelative(11.65f, 11.65f, 0f, false, true, -2.41f, 8.85f)
                lineTo(36.8f, 205.61f)
                arcTo(4f, 4f, 0f, false, false, 40f, 212f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _ListNumbers!!
    }

@Suppress("ObjectPropertyName")
private var _ListNumbers: ImageVector? = null
