package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FileImage: ImageVector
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
                moveTo(114f, 145.34f)
                arcToRelative(12f, 12f, 0f, false, false, -20f, 0f)
                lineTo(79f, 167.82f)
                lineTo(72.3f, 157.73f)
                arcToRelative(12f, 12f, 0f, false, false, -20.07f, 0.17f)
                lineTo(13.91f, 217.51f)
                arcTo(12f, 12f, 0f, false, false, 24f, 236f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, 10f, -18.66f)
                close()
                moveTo(46f, 212f)
                lineTo(62.5f, 186.3f)
                lineToRelative(6.55f, 9.81f)
                arcToRelative(12f, 12f, 0f, false, false, 20f, 0f)
                lineToRelative(15f, -22.48f)
                lineTo(129.58f, 212f)
                close()
                moveTo(216.49f, 79.51f)
                lineToRelative(-56f, -56f)
                arcTo(12f, 12f, 0f, false, false, 152f, 20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 40f)
                verticalLineToRelative(84f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(76f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                verticalLineTo(212f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(4f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 216.49f, 79.51f)
                close()
                moveTo(160f, 57f)
                lineToRelative(23f, 23f)
                horizontalLineTo(160f)
                close()
            }
        }.build()
        return _FileImage!!
    }

@Suppress("ObjectPropertyName")
private var _FileImage: ImageVector? = null
