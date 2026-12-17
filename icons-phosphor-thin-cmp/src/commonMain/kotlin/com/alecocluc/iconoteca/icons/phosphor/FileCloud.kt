package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FileCloud: ImageVector
    get() {
        if (_FileCloud != null) {
            return _FileCloud!!
        }
        _FileCloud = ImageVector.Builder(
            name = "FileCloud",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.83f, 85.17f)
                lineToRelative(-56f, -56f)
                arcTo(4f, 4f, 0f, false, false, 152f, 28f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 40f)
                verticalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(92f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(52f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 210.83f, 85.17f)
                close()
                moveTo(156f, 41.65f)
                lineTo(198.34f, 84f)
                horizontalLineTo(156f)
                close()
                moveTo(108f, 132f)
                arcToRelative(47.72f, 47.72f, 0f, false, false, -45.3f, 32f)
                horizontalLineTo(60f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, 64f)
                horizontalLineToRelative(48f)
                arcToRelative(48f, 48f, 0f, false, false, 0f, -96f)
                close()
                moveToRelative(0f, 88f)
                horizontalLineTo(60f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, -48f)
                horizontalLineToRelative(0.66f)
                curveToRelative(-0.2f, 1.2f, -0.35f, 2.41f, -0.46f, 3.64f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0.72f)
                arcToRelative(41.2f, 41.2f, 0f, false, true, 1.23f, -6.92f)
                arcToRelative(4.68f, 4.68f, 0f, false, false, 0.21f, -0.73f)
                arcTo(40f, 40f, 0f, true, true, 108f, 220f)
                close()
            }
        }.build()
        return _FileCloud!!
    }

@Suppress("ObjectPropertyName")
private var _FileCloud: ImageVector? = null
