package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FileImage: ImageVector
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
                moveTo(109f, 148.67f)
                arcToRelative(6f, 6f, 0f, false, false, -10f, 0f)
                lineTo(76.46f, 182.5f)
                lineTo(65.05f, 164.76f)
                arcToRelative(6f, 6f, 0f, false, false, -10.1f, 0f)
                lineToRelative(-36f, 56f)
                arcTo(6f, 6f, 0f, false, false, 24f, 230f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, 5f, -9.33f)
                close()
                moveTo(35f, 218f)
                lineToRelative(25f, -38.9f)
                lineToRelative(11.32f, 17.6f)
                arcToRelative(6f, 6f, 0f, false, false, 10f, 0.08f)
                lineToRelative(22.64f, -34f)
                lineTo(140.79f, 218f)
                close()
                moveTo(212.24f, 83.76f)
                lineToRelative(-56f, -56f)
                arcTo(6f, 6f, 0f, false, false, 152f, 26f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 40f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(90f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(50f)
                verticalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-8f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(8f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 212.24f, 83.76f)
                close()
                moveTo(158f, 46.48f)
                lineTo(193.52f, 82f)
                horizontalLineTo(158f)
                close()
            }
        }.build()
        return _FileImage!!
    }

@Suppress("ObjectPropertyName")
private var _FileImage: ImageVector? = null
