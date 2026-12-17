package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CursorClick: ImageVector
    get() {
        if (_CursorClick != null) {
            return _CursorClick!!
        }
        _CursorClick = ImageVector.Builder(
            name = "CursorClick",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168.23f, 135.75f)
                arcToRelative(2f, 2f, 0f, false, true, -0.55f, -1.79f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, 1.17f, -1.46f)
                lineTo(213.61f, 113f)
                arcTo(14f, 14f, 0f, false, false, 212.38f, 87f)
                lineTo(52.3f, 34.7f)
                arcTo(14f, 14f, 0f, false, false, 34.7f, 52.3f)
                lineTo(87f, 212.38f)
                arcTo(13.85f, 13.85f, 0f, false, false, 99.58f, 222f)
                curveToRelative(0.23f, 0f, 0.45f, 0f, 0.68f, 0f)
                arcTo(13.85f, 13.85f, 0f, false, false, 113f, 213.61f)
                horizontalLineToRelative(0f)
                lineToRelative(19.46f, -44.76f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, 1.46f, -1.17f)
                arcToRelative(2f, 2f, 0f, false, true, 1.79f, 0.55f)
                lineToRelative(49.66f, 49.67f)
                arcToRelative(14f, 14f, 0f, false, false, 19.8f, 0f)
                lineToRelative(12.69f, -12.69f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -19.8f)
                close()
                moveToRelative(41.18f, 61f)
                lineToRelative(-12.68f, 12.68f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 0f)
                lineToRelative(-49.67f, -49.66f)
                arcToRelative(14f, 14f, 0f, false, false, -22.74f, 4.31f)
                lineTo(102f, 208.82f)
                arcToRelative(1.81f, 1.81f, 0f, false, true, -1.88f, 1.18f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, -1.77f, -1.35f)
                lineTo(46.11f, 48.58f)
                arcTo(2f, 2f, 0f, false, true, 47.93f, 46f)
                arcToRelative(2.33f, 2.33f, 0f, false, true, 0.65f, 0.11f)
                lineTo(208.65f, 98.38f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, 1.35f, 1.77f)
                arcToRelative(1.82f, 1.82f, 0f, false, true, -1.18f, 1.88f)
                lineToRelative(-44.76f, 19.46f)
                arcToRelative(14f, 14f, 0f, false, false, -4.31f, 22.74f)
                lineToRelative(49.66f, 49.67f)
                arcTo(2f, 2f, 0f, false, true, 209.41f, 196.73f)
                close()
                moveTo(90f, 24f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveTo(10f, 96f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(16f)
                arcTo(6f, 6f, 0f, false, true, 10f, 96f)
                close()
                moveTo(122.63f, 29.32f)
                lineToRelative(8f, -16f)
                arcToRelative(6f, 6f, 0f, false, true, 10.74f, 5.37f)
                lineToRelative(-8f, 16f)
                arcToRelative(6f, 6f, 0f, true, true, -10.74f, -5.36f)
                close()
                moveToRelative(-85.26f, 96f)
                arcToRelative(6f, 6f, 0f, false, true, -2.69f, 8.05f)
                lineToRelative(-16f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, -5.36f, -10.74f)
                lineToRelative(16f, -8f)
                arcTo(6f, 6f, 0f, false, true, 37.37f, 125.32f)
                close()
            }
        }.build()
        return _CursorClick!!
    }

@Suppress("ObjectPropertyName")
private var _CursorClick: ImageVector? = null
