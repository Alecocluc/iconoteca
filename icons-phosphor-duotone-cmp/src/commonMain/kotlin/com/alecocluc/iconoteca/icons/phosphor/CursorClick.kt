package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CursorClick: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(213.66f, 201f)
                lineTo(201f, 213.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.31f, 0f)
                lineTo(140f, 164f)
                arcToRelative(8f, 8f, 0f, false, false, -13f, 2.46f)
                lineToRelative(-19.46f, 44.77f)
                arcToRelative(8f, 8f, 0f, false, true, -14.85f, -0.71f)
                lineTo(40.41f, 50.44f)
                arcToRelative(8f, 8f, 0f, false, true, 10f, -10f)
                lineTo(210.51f, 92.68f)
                arcToRelative(8f, 8f, 0f, false, true, 0.71f, 14.85f)
                lineTo(166.45f, 127f)
                arcTo(8f, 8f, 0f, false, false, 164f, 140f)
                lineToRelative(49.67f, 49.67f)
                arcTo(8f, 8f, 0f, false, true, 213.66f, 201f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(169.64f, 134.33f)
                lineToRelative(44.77f, -19.46f)
                arcTo(16f, 16f, 0f, false, false, 213f, 85.07f)
                lineTo(52.92f, 32.8f)
                arcTo(16f, 16f, 0f, false, false, 32.8f, 52.92f)
                lineTo(85.07f, 213f)
                arcToRelative(15.83f, 15.83f, 0f, false, false, 14.41f, 11f)
                lineToRelative(0.79f, 0f)
                arcToRelative(15.83f, 15.83f, 0f, false, false, 14.6f, -9.59f)
                horizontalLineToRelative(0f)
                lineToRelative(19.46f, -44.77f)
                lineTo(184f, 219.31f)
                arcToRelative(16f, 16f, 0f, false, false, 22.63f, 0f)
                lineToRelative(12.68f, -12.68f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -22.63f)
                close()
                moveToRelative(-69.48f, 73.76f)
                lineToRelative(0.06f, -0.05f)
                close()
                moveToRelative(95.15f, -0.09f)
                lineToRelative(-49.66f, -49.67f)
                arcToRelative(16f, 16f, 0f, false, false, -26f, 4.94f)
                lineToRelative(-19.42f, 44.65f)
                lineTo(48f, 48f)
                lineToRelative(159.87f, 52.21f)
                lineToRelative(-44.64f, 19.41f)
                arcToRelative(16f, 16f, 0f, false, false, -4.94f, 26f)
                lineTo(208f, 195.31f)
                close()
                moveTo(88f, 24f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveTo(8f, 96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(16f)
                arcTo(8f, 8f, 0f, false, true, 8f, 96f)
                close()
                moveTo(120.85f, 28.42f)
                lineToRelative(8f, -16f)
                arcToRelative(8f, 8f, 0f, false, true, 14.31f, 7.16f)
                lineToRelative(-8f, 16f)
                arcToRelative(8f, 8f, 0f, true, true, -14.31f, -7.16f)
                close()
                moveToRelative(-81.69f, 96f)
                arcToRelative(8f, 8f, 0f, false, true, -3.58f, 10.74f)
                lineToRelative(-16f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, -14.31f)
                lineToRelative(16f, -8f)
                arcTo(8f, 8f, 0f, false, true, 39.16f, 124.42f)
                close()
            }
        }.build()
        return _CursorClick!!
    }

@Suppress("ObjectPropertyName")
private var _CursorClick: ImageVector? = null
