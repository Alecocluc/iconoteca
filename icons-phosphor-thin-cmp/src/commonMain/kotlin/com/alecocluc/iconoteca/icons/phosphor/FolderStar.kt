package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FolderStar: ImageVector
    get() {
        if (_FolderStar != null) {
            return _FolderStar!!
        }
        _FolderStar = ImageVector.Builder(
            name = "FolderStar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 84f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(129.66f)
                lineTo(101.17f, 47.51f)
                arcTo(11.93f, 11.93f, 0f, false, false, 92.69f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(200.61f)
                arcTo(11.4f, 11.4f, 0f, false, false, 39.38f, 212f)
                horizontalLineToRelative(81.18f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(39.38f)
                arcTo(3.39f, 3.39f, 0f, false, true, 36f, 200.61f)
                verticalLineTo(84f)
                close()
                moveTo(40f, 52f)
                horizontalLineTo(92.69f)
                arcToRelative(4f, 4f, 0f, false, true, 2.82f, 1.17f)
                lineTo(118.34f, 76f)
                horizontalLineTo(36f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 40f, 52f)
                close()
                moveTo(235.81f, 160.41f)
                arcToRelative(4f, 4f, 0f, false, false, -3.5f, -2.79f)
                lineToRelative(-32.24f, -2.49f)
                lineToRelative(-12.4f, -28.72f)
                arcToRelative(4f, 4f, 0f, false, false, -7.34f, 0f)
                lineToRelative(-12.4f, 28.72f)
                lineToRelative(-32.24f, 2.49f)
                arcToRelative(4f, 4f, 0f, false, false, -2.24f, 7.08f)
                lineToRelative(24.46f, 20.19f)
                lineTo(150.45f, 215f)
                arcToRelative(4f, 4f, 0f, false, false, 5.91f, 4.41f)
                lineTo(184f, 203.18f)
                lineToRelative(27.64f, 16.27f)
                arcToRelative(4f, 4f, 0f, false, false, 2f, 0.55f)
                arcToRelative(4.05f, 4.05f, 0f, false, false, 2.39f, -0.79f)
                arcToRelative(4f, 4f, 0f, false, false, 1.49f, -4.17f)
                lineToRelative(-7.46f, -30.15f)
                lineToRelative(24.46f, -20.19f)
                arcTo(4f, 4f, 0f, false, false, 235.81f, 160.41f)
                close()
                moveToRelative(-32.76f, 19.91f)
                arcToRelative(4f, 4f, 0f, false, false, -1.33f, 4.05f)
                lineToRelative(5.78f, 23.36f)
                lineTo(186f, 195.09f)
                arcToRelative(4f, 4f, 0f, false, false, -4.06f, 0f)
                lineTo(160.5f, 207.73f)
                lineToRelative(5.78f, -23.36f)
                arcToRelative(4f, 4f, 0f, false, false, -1.33f, -4.05f)
                lineToRelative(-18.76f, -15.48f)
                lineTo(171f, 162.92f)
                arcToRelative(4f, 4f, 0f, false, false, 3.36f, -2.4f)
                lineTo(184f, 138.1f)
                lineToRelative(9.68f, 22.42f)
                arcToRelative(4f, 4f, 0f, false, false, 3.36f, 2.4f)
                lineToRelative(24.77f, 1.92f)
                close()
            }
        }.build()
        return _FolderStar!!
    }

@Suppress("ObjectPropertyName")
private var _FolderStar: ImageVector? = null
