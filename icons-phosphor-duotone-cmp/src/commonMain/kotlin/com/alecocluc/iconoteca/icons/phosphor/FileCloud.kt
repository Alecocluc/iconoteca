package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileCloud: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 88f)
                horizontalLineTo(152f)
                verticalLineTo(32f)
                close()
                moveTo(108f, 136f)
                arcToRelative(44f, 44f, 0f, false, false, -42.34f, 32f)
                verticalLineToRelative(0f)
                horizontalLineTo(60f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 56f)
                horizontalLineToRelative(48f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, -88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 82.34f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                horizontalLineToRelative(88f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                verticalLineTo(216f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 82.34f)
                close()
                moveTo(160f, 51.31f)
                lineTo(188.69f, 80f)
                horizontalLineTo(160f)
                close()
                moveTo(108f, 128f)
                arcToRelative(52f, 52f, 0f, false, false, -48f, 32f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, 72f)
                horizontalLineToRelative(48f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, -104f)
                close()
                moveToRelative(0f, 88f)
                horizontalLineTo(60f)
                arcToRelative(20f, 20f, 0f, false, true, -3.81f, -39.64f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0.36f)
                arcToRelative(38f, 38f, 0f, false, true, 1.06f, -6.09f)
                arcToRelative(7.56f, 7.56f, 0f, false, false, 0.27f, -1f)
                arcTo(36f, 36f, 0f, true, true, 108f, 216f)
                close()
            }
        }.build()
        return _FileCloud!!
    }

@Suppress("ObjectPropertyName")
private var _FileCloud: ImageVector? = null
