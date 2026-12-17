package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CursorClick: ImageVector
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
                moveTo(166.82f, 137.16f)
                arcToRelative(4f, 4f, 0f, false, true, 1.23f, -6.5f)
                lineToRelative(44.76f, -19.46f)
                arcToRelative(12f, 12f, 0f, false, false, -1.05f, -22.33f)
                lineTo(51.68f, 36.6f)
                arcTo(12f, 12f, 0f, false, false, 36.6f, 51.68f)
                lineTo(88.87f, 211.76f)
                arcTo(11.88f, 11.88f, 0f, false, false, 99.67f, 220f)
                horizontalLineToRelative(0.59f)
                arcToRelative(11.85f, 11.85f, 0f, false, false, 10.94f, -7.19f)
                lineToRelative(19.46f, -44.76f)
                arcToRelative(4f, 4f, 0f, false, true, 6.5f, -1.23f)
                lineToRelative(49.67f, 49.67f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(12.69f, -12.69f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                close()
                moveToRelative(44f, 61f)
                lineToRelative(-12.69f, 12.69f)
                arcToRelative(4f, 4f, 0f, false, true, -5.65f, 0f)
                lineToRelative(-49.67f, -49.67f)
                arcToRelative(12f, 12f, 0f, false, false, -8.48f, -3.52f)
                arcToRelative(11.44f, 11.44f, 0f, false, false, -2.25f, 0.22f)
                arcToRelative(12f, 12f, 0f, false, false, -8.76f, 7f)
                lineToRelative(-19.46f, 44.76f)
                arcToRelative(4f, 4f, 0f, false, true, -7.39f, -0.35f)
                lineTo(44.21f, 49.2f)
                arcToRelative(4f, 4f, 0f, false, true, 5f, -5f)
                lineTo(209.27f, 96.48f)
                arcToRelative(3.95f, 3.95f, 0f, false, true, 0.35f, 7.38f)
                lineToRelative(-44.76f, 19.47f)
                arcToRelative(12f, 12f, 0f, false, false, -3.7f, 19.49f)
                lineToRelative(49.67f, 49.67f)
                arcTo(4f, 4f, 0f, false, true, 210.83f, 198.14f)
                close()
                moveTo(92f, 24f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveTo(12f, 96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(16f)
                arcTo(4f, 4f, 0f, false, true, 12f, 96f)
                close()
                moveTo(124.42f, 30.21f)
                lineToRelative(8f, -16f)
                arcToRelative(4f, 4f, 0f, false, true, 7.16f, 3.58f)
                lineToRelative(-8f, 16f)
                arcToRelative(4f, 4f, 0f, false, true, -7.16f, -3.58f)
                close()
                moveToRelative(-88.84f, 96f)
                arcToRelative(4f, 4f, 0f, false, true, -1.79f, 5.37f)
                lineToRelative(-16f, 8f)
                arcTo(4.05f, 4.05f, 0f, false, true, 16f, 140f)
                arcToRelative(4f, 4f, 0f, false, true, -1.79f, -7.58f)
                lineToRelative(16f, -8f)
                arcTo(4f, 4f, 0f, false, true, 35.58f, 126.21f)
                close()
            }
        }.build()
        return _CursorClick!!
    }

@Suppress("ObjectPropertyName")
private var _CursorClick: ImageVector? = null
