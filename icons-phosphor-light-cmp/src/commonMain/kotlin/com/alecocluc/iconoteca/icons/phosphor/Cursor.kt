package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Cursor: ImageVector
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
                moveTo(168.23f, 135.74f)
                arcToRelative(2f, 2f, 0f, false, true, 0.62f, -3.25f)
                lineTo(213.61f, 113f)
                arcTo(14f, 14f, 0f, false, false, 212.38f, 87f)
                lineTo(52.29f, 34.7f)
                arcTo(13.95f, 13.95f, 0f, false, false, 34.7f, 52.29f)
                lineTo(87f, 212.38f)
                arcToRelative(13.82f, 13.82f, 0f, false, false, 12.6f, 9.6f)
                curveToRelative(0.23f, 0f, 0.46f, 0f, 0.69f, 0f)
                arcTo(13.84f, 13.84f, 0f, false, false, 113f, 213.61f)
                horizontalLineToRelative(0f)
                lineToRelative(19.46f, -44.76f)
                arcToRelative(2f, 2f, 0f, false, true, 3.25f, -0.62f)
                lineToRelative(49.67f, 49.67f)
                arcToRelative(14f, 14f, 0f, false, false, 19.8f, 0f)
                lineToRelative(12.69f, -12.69f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -19.8f)
                close()
                moveToRelative(41.18f, 61f)
                lineToRelative(-12.68f, 12.68f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 0f)
                lineToRelative(-49.67f, -49.67f)
                arcToRelative(14f, 14f, 0f, false, false, -22.74f, 4.32f)
                lineTo(102f, 208.82f)
                arcToRelative(2f, 2f, 0f, false, true, -3.65f, -0.17f)
                lineTo(46.11f, 48.57f)
                arcToRelative(1.87f, 1.87f, 0f, false, true, 0.47f, -2f)
                arcTo(1.92f, 1.92f, 0f, false, true, 47.93f, 46f)
                arcToRelative(2.22f, 2.22f, 0f, false, true, 0.64f, 0.1f)
                lineTo(208.65f, 98.38f)
                arcToRelative(2f, 2f, 0f, false, true, 0.17f, 3.65f)
                lineToRelative(-44.76f, 19.46f)
                arcToRelative(14f, 14f, 0f, false, false, -4.32f, 22.74f)
                lineToRelative(49.67f, 49.67f)
                arcTo(2f, 2f, 0f, false, true, 209.41f, 196.73f)
                close()
            }
        }.build()
        return _Cursor!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor: ImageVector? = null
