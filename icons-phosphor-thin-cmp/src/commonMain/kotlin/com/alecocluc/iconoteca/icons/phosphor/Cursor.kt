package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Cursor: ImageVector
    get() {
        if (_Cursor != null) {
            return _Cursor!!
        }
        _Cursor = ImageVector.Builder(
            name = "Cursor",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(166.81f, 137.16f)
                arcToRelative(4f, 4f, 0f, false, true, 1.24f, -6.5f)
                lineToRelative(44.76f, -19.46f)
                arcToRelative(12f, 12f, 0f, false, false, -1.05f, -22.33f)
                lineTo(51.67f, 36.6f)
                arcTo(12f, 12f, 0f, false, false, 36.6f, 51.67f)
                lineTo(88.87f, 211.76f)
                arcTo(11.86f, 11.86f, 0f, false, false, 99.67f, 220f)
                horizontalLineToRelative(0.58f)
                arcToRelative(11.86f, 11.86f, 0f, false, false, 11f, -7.19f)
                lineToRelative(19.46f, -44.76f)
                arcToRelative(3.92f, 3.92f, 0f, false, true, 2.92f, -2.34f)
                arcToRelative(4f, 4f, 0f, false, true, 3.58f, 1.1f)
                lineToRelative(49.67f, 49.68f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(12.69f, -12.69f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                close()
                moveToRelative(44f, 61f)
                lineToRelative(-12.69f, 12.69f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-49.67f, -49.67f)
                arcToRelative(12f, 12f, 0f, false, false, -8.48f, -3.52f)
                arcToRelative(12.21f, 12.21f, 0f, false, false, -2.24f, 0.21f)
                arcToRelative(12f, 12f, 0f, false, false, -8.77f, 7f)
                lineToRelative(-19.46f, 44.76f)
                arcToRelative(4f, 4f, 0f, false, true, -7.39f, -0.35f)
                lineTo(44.2f, 49.19f)
                arcToRelative(4f, 4f, 0f, false, true, 5f, -5f)
                lineTo(209.27f, 96.47f)
                arcToRelative(4f, 4f, 0f, false, true, 0.35f, 7.39f)
                lineToRelative(-44.76f, 19.46f)
                arcToRelative(12f, 12f, 0f, false, false, -3.7f, 19.49f)
                lineToRelative(49.67f, 49.67f)
                arcTo(4f, 4f, 0f, false, true, 210.83f, 198.14f)
                close()
            }
        }.build()
        return _Cursor!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor: ImageVector? = null
