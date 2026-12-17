package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Bicycle: ImageVector
    get() {
        if (_Bicycle != null) {
            return _Bicycle!!
        }
        _Bicycle = ImageVector.Builder(
            name = "Bicycle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 116f)
                arcToRelative(43.66f, 43.66f, 0f, false, false, -18.62f, 4.15f)
                lineTo(159f, 68f)
                horizontalLineToRelative(33f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, -3.46f, 6f)
                lineTo(163.7f, 92f)
                horizontalLineTo(97f)
                lineTo(79.46f, 62f)
                arcTo(4f, 4f, 0f, false, false, 76f, 60f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(73.7f)
                lineTo(89.89f, 95.76f)
                lineTo(70.57f, 122.25f)
                arcTo(44.21f, 44.21f, 0f, true, false, 77f, 127f)
                lineTo(94.29f, 103.3f)
                lineTo(128.54f, 162f)
                arcToRelative(4f, 4f, 0f, false, false, 3.46f, 2f)
                arcToRelative(4.11f, 4.11f, 0f, false, false, 2f, -0.54f)
                arcToRelative(4f, 4f, 0f, false, false, 1.44f, -5.48f)
                lineToRelative(-33.83f, -58f)
                horizontalLineToRelative(66.74f)
                lineToRelative(14.11f, 24.19f)
                arcTo(44f, 44f, 0f, true, false, 208f, 116f)
                close()
                moveTo(84f, 160f)
                arcToRelative(36f, 36f, 0f, true, true, -18.16f, -31.25f)
                lineTo(44.77f, 157.64f)
                arcToRelative(4f, 4f, 0f, false, false, 6.46f, 4.72f)
                lineToRelative(21.07f, -28.9f)
                arcTo(35.92f, 35.92f, 0f, false, true, 84f, 160f)
                close()
                moveToRelative(124f, 36f)
                arcToRelative(36f, 36f, 0f, false, true, -21.47f, -64.88f)
                lineToRelative(18f, 30.9f)
                arcToRelative(4f, 4f, 0f, false, false, 3.46f, 2f)
                arcToRelative(4.11f, 4.11f, 0f, false, false, 2f, -0.54f)
                arcToRelative(4f, 4f, 0f, false, false, 1.44f, -5.48f)
                lineToRelative(-18f, -30.89f)
                arcTo(36f, 36f, 0f, true, true, 208f, 196f)
                close()
            }
        }.build()
        return _Bicycle!!
    }

@Suppress("ObjectPropertyName")
private var _Bicycle: ImageVector? = null
