package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FileImage: ImageVector
    get() {
        if (_FileImage != null) {
            return _FileImage!!
        }
        _FileImage = ImageVector.Builder(
            name = "FileImage",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(107.33f, 149.78f)
                arcToRelative(4f, 4f, 0f, false, false, -6.66f, 0f)
                lineTo(76.42f, 186.15f)
                lineTo(63.36f, 165.84f)
                arcToRelative(4f, 4f, 0f, false, false, -6.72f, 0f)
                lineToRelative(-36f, 56f)
                arcTo(4f, 4f, 0f, false, false, 24f, 228f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, 3.33f, -6.22f)
                close()
                moveTo(31.33f, 220f)
                lineTo(60f, 175.4f)
                lineToRelative(13f, 20.22f)
                arcToRelative(4f, 4f, 0f, false, false, 3.33f, 1.83f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, 3.36f, -1.78f)
                lineTo(104f, 159.21f)
                lineTo(144.53f, 220f)
                close()
                moveTo(210.83f, 85.17f)
                lineToRelative(-56f, -56f)
                arcTo(4f, 4f, 0f, false, false, 152f, 28f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 40f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(92f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(52f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineToRelative(-8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 210.83f, 85.17f)
                close()
                moveTo(156f, 84f)
                verticalLineTo(41.65f)
                lineTo(198.34f, 84f)
                close()
            }
        }.build()
        return _FileImage!!
    }

@Suppress("ObjectPropertyName")
private var _FileImage: ImageVector? = null
