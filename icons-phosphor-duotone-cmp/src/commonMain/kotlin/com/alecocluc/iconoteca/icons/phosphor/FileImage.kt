package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileImage: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(104f, 152f)
                lineToRelative(48f, 72f)
                horizontalLineTo(24f)
                lineToRelative(36f, -56f)
                lineToRelative(16.36f, 25.45f)
                close()
                moveTo(152f, 32f)
                verticalLineTo(88f)
                horizontalLineToRelative(56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110.66f, 147.56f)
                arcToRelative(8f, 8f, 0f, false, false, -13.32f, 0f)
                lineTo(76.49f, 178.85f)
                lineToRelative(-9.76f, -15.18f)
                arcToRelative(8f, 8f, 0f, false, false, -13.46f, 0f)
                lineToRelative(-36f, 56f)
                arcTo(8f, 8f, 0f, false, false, 24f, 232f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 6.66f, -12.44f)
                close()
                moveTo(38.65f, 216f)
                lineTo(60f, 182.79f)
                lineToRelative(9.63f, 15f)
                arcToRelative(8f, 8f, 0f, false, false, 6.67f, 3.67f)
                arcTo(7.91f, 7.91f, 0f, false, false, 83f, 197.89f)
                lineToRelative(21f, -31.47f)
                lineTo(137.05f, 216f)
                close()
                moveToRelative(175f, -133.66f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                horizontalLineToRelative(88f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                verticalLineTo(216f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 82.34f)
                close()
                moveTo(160f, 51.31f)
                lineTo(188.69f, 80f)
                horizontalLineTo(160f)
                close()
            }
        }.build()
        return _FileImage!!
    }

@Suppress("ObjectPropertyName")
private var _FileImage: ImageVector? = null
