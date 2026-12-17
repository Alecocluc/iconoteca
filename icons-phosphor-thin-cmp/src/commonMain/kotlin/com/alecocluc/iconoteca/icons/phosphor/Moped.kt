package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Moped: ImageVector
    get() {
        if (_Moped != null) {
            return _Moped!!
        }
        _Moped = ImageVector.Builder(
            name = "Moped",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 132f)
                arcToRelative(35.7f, 35.7f, 0f, false, false, -8.82f, 1.1f)
                lineTo(171.75f, 38.6f)
                arcTo(4f, 4f, 0f, false, false, 168f, 36f)
                horizontalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(29.23f)
                lineToRelative(34.47f, 91.92f)
                arcTo(36.06f, 36.06f, 0f, false, false, 180.23f, 164f)
                horizontalLineTo(133.77f)
                lineToRelative(-26f, -69.4f)
                arcTo(4f, 4f, 0f, false, false, 104f, 92f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(36f)
                verticalLineToRelative(20f)
                arcTo(52.1f, 52.1f, 0f, false, false, 4f, 168f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(20.23f)
                arcToRelative(36f, 36f, 0f, false, false, 71.54f, 0f)
                horizontalLineToRelative(88.46f)
                arcTo(36f, 36f, 0f, true, false, 216f, 132f)
                close()
                moveTo(41.33f, 126.5f)
                arcTo(4f, 4f, 0f, false, false, 44f, 122.73f)
                verticalLineTo(100f)
                horizontalLineToRelative(57.23f)
                lineToRelative(24f, 64f)
                horizontalLineToRelative(-113f)
                arcTo(44.1f, 44.1f, 0f, false, true, 41.33f, 126.5f)
                close()
                moveTo(56f, 196f)
                arcToRelative(28f, 28f, 0f, false, true, -27.71f, -24f)
                horizontalLineTo(83.71f)
                arcTo(28f, 28f, 0f, false, true, 56f, 196f)
                close()
                moveToRelative(160f, 0f)
                arcToRelative(28f, 28f, 0f, false, true, -13.47f, -52.54f)
                lineToRelative(9.72f, 25.94f)
                arcToRelative(4f, 4f, 0f, true, false, 7.5f, -2.8f)
                lineTo(210f, 140.65f)
                arcTo(28f, 28f, 0f, true, true, 216f, 196f)
                close()
            }
        }.build()
        return _Moped!!
    }

@Suppress("ObjectPropertyName")
private var _Moped: ImageVector? = null
