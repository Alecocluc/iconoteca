package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Feather: ImageVector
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
                moveTo(236f, 80f)
                arcTo(60f, 60f, 0f, false, false, 133.59f, 37.56f)
                lineTo(63.52f, 106.83f)
                arcTo(11.9f, 11.9f, 0f, false, false, 60f, 115.31f)
                verticalLineToRelative(75f)
                lineTo(29.17f, 221.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineTo(65.66f, 196f)
                horizontalLineToRelative(75f)
                arcToRelative(12f, 12f, 0f, false, false, 8.48f, -3.51f)
                lineToRelative(0f, 0f)
                lineTo(218f, 122.83f)
                horizontalLineToRelative(0f)
                lineToRelative(0.4f, -0.4f)
                arcTo(59.63f, 59.63f, 0f, false, false, 236f, 80f)
                close()
                moveTo(139.23f, 43.23f)
                arcTo(52f, 52f, 0f, false, true, 213.5f, 116f)
                horizontalLineTo(145.66f)
                lineToRelative(41.17f, -41.17f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineTo(116f, 134.34f)
                verticalLineTo(66.19f)
                close()
                moveTo(68f, 115.31f)
                arcToRelative(4f, 4f, 0f, false, true, 1.16f, -2.81f)
                lineTo(108f, 74.1f)
                verticalLineToRelative(68.24f)
                lineToRelative(-40f, 40f)
                close()
                moveToRelative(75.51f, 71.52f)
                arcToRelative(4f, 4f, 0f, false, true, -2.82f, 1.17f)
                horizontalLineToRelative(-67f)
                lineToRelative(64f, -64f)
                horizontalLineToRelative(68f)
                close()
            }
        }.build()
        return _Feather!!
    }

@Suppress("ObjectPropertyName")
private var _Feather: ImageVector? = null
