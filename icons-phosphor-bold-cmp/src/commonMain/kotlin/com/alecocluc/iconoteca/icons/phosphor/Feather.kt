package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Feather: ImageVector
    get() {
        if (_Feather != null) {
            return _Feather!!
        }
        _Feather = ImageVector.Builder(
            name = "Feather",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224.11f, 31.92f)
                arcTo(68f, 68f, 0f, false, false, 128f, 31.87f)
                lineToRelative(-70.12f, 69.3f)
                arcTo(19.91f, 19.91f, 0f, false, false, 52f, 115.31f)
                verticalLineTo(187f)
                lineTo(23.52f, 215.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineTo(69f, 204f)
                horizontalLineTo(140.7f)
                arcToRelative(19.87f, 19.87f, 0f, false, false, 14.15f, -5.86f)
                lineToRelative(0.05f, 0f)
                lineToRelative(69.21f, -70f)
                arcTo(68.06f, 68.06f, 0f, false, false, 224.11f, 31.92f)
                close()
                moveToRelative(-79.21f, 17f)
                arcTo(44f, 44f, 0f, false, true, 210f, 108f)
                horizontalLineTo(165f)
                lineToRelative(27.52f, -27.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(124f, 115f)
                verticalLineTo(69.54f)
                close()
                moveTo(76f, 117f)
                lineToRelative(24f, -23.72f)
                verticalLineTo(139f)
                lineTo(76f, 163f)
                close()
                moveToRelative(63f, 63f)
                horizontalLineTo(93f)
                lineToRelative(48f, -48f)
                horizontalLineToRelative(45.5f)
                close()
            }
        }.build()
        return _Feather!!
    }

@Suppress("ObjectPropertyName")
private var _Feather: ImageVector? = null
