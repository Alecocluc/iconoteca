package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ListNumbers: ImageVector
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
                moveTo(228f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(116f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 128f)
                close()
                moveTo(116f, 76f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(116f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveTo(216f, 180f)
                horizontalLineTo(116f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(44f, 59.31f)
                verticalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 50.64f, 29.27f)
                lineToRelative(-16f, 8f)
                arcToRelative(12f, 12f, 0f, false, false, 9.36f, 22f)
                close()
                moveToRelative(39.73f, 96.86f)
                arcToRelative(27.7f, 27.7f, 0f, false, false, -11.2f, -18.63f)
                arcTo(28.89f, 28.89f, 0f, false, false, 32.9f, 143f)
                arcToRelative(27.71f, 27.71f, 0f, false, false, -4.17f, 7.54f)
                arcToRelative(12f, 12f, 0f, false, false, 22.55f, 8.21f)
                arcToRelative(4f, 4f, 0f, false, true, 0.58f, -1f)
                arcToRelative(4.78f, 4.78f, 0f, false, true, 6.5f, -0.82f)
                arcToRelative(3.82f, 3.82f, 0f, false, true, 1.61f, 2.6f)
                arcToRelative(3.63f, 3.63f, 0f, false, true, -0.77f, 2.77f)
                lineToRelative(-0.13f, 0.17f)
                lineTo(30.39f, 200.82f)
                arcTo(12f, 12f, 0f, false, false, 40f, 220f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(64f)
                lineToRelative(14.28f, -19.11f)
                arcTo(27.48f, 27.48f, 0f, false, false, 83.73f, 156.17f)
                close()
            }
        }.build()
        return _ListNumbers!!
    }

@Suppress("ObjectPropertyName")
private var _ListNumbers: ImageVector? = null
