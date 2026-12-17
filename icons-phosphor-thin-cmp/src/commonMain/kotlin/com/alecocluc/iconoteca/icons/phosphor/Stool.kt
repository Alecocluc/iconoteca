package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Stool: ImageVector
    get() {
        if (_Stool != null) {
            return _Stool!!
        }
        _Stool = ImageVector.Builder(
            name = "Stool",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(196f, 64f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 40f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 72f, 76f)
                horizontalLineTo(83.32f)
                lineTo(60.05f, 223.38f)
                arcTo(4f, 4f, 0f, false, false, 63.38f, 228f)
                arcTo(4.46f, 4.46f, 0f, false, false, 64f, 228f)
                arcTo(4f, 4f, 0f, false, false, 68f, 224.62f)
                lineTo(76.26f, 172f)
                horizontalLineTo(179.74f)
                lineToRelative(8.31f, 52.62f)
                arcTo(4f, 4f, 0f, false, false, 192f, 228f)
                arcToRelative(4.46f, 4.46f, 0f, false, false, 0.63f, -0.05f)
                arcToRelative(4f, 4f, 0f, false, false, 3.33f, -4.57f)
                lineTo(172.68f, 76f)
                horizontalLineTo(184f)
                arcTo(12f, 12f, 0f, false, false, 196f, 64f)
                close()
                moveTo(68f, 64f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(72f)
                arcTo(4f, 4f, 0f, false, true, 68f, 64f)
                close()
                moveTo(178.48f, 164f)
                horizontalLineToRelative(-101f)
                lineToRelative(13.9f, -88f)
                horizontalLineToRelative(73.16f)
                close()
            }
        }.build()
        return _Stool!!
    }

@Suppress("ObjectPropertyName")
private var _Stool: ImageVector? = null
