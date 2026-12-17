package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ListNumbers: ImageVector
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
                moveTo(222f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(216f)
                arcTo(6f, 6f, 0f, false, true, 222f, 128f)
                close()
                moveTo(104f, 70f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveTo(216f, 186f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(42.68f, 53.37f)
                lineTo(50f, 49.71f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -8.68f, -5.37f)
                lineToRelative(-16f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, 5.36f, 10.74f)
                close()
                moveTo(72f, 202f)
                horizontalLineTo(52f)
                lineToRelative(21.48f, -28.74f)
                arcTo(21.5f, 21.5f, 0f, false, false, 77.79f, 157f)
                arcTo(21.75f, 21.75f, 0f, false, false, 69f, 142.38f)
                arcToRelative(22.86f, 22.86f, 0f, false, false, -31.35f, 4.31f)
                arcToRelative(22.18f, 22.18f, 0f, false, false, -3.28f, 5.92f)
                arcToRelative(6f, 6f, 0f, false, false, 11.28f, 4.11f)
                arcToRelative(9.87f, 9.87f, 0f, false, true, 1.48f, -2.67f)
                arcToRelative(10.78f, 10.78f, 0f, false, true, 14.78f, -2f)
                arcToRelative(9.89f, 9.89f, 0f, false, true, 4f, 6.61f)
                arcToRelative(9.64f, 9.64f, 0f, false, true, -2f, 7.28f)
                lineToRelative(-0.06f, 0.09f)
                lineTo(35.2f, 204.41f)
                arcTo(6f, 6f, 0f, false, false, 40f, 214f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _ListNumbers!!
    }

@Suppress("ObjectPropertyName")
private var _ListNumbers: ImageVector? = null
