package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Rug: ImageVector
    get() {
        if (_Rug != null) {
            return _Rug!!
        }
        _Rug = ImageVector.Builder(
            name = "Rug",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 18f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(42f)
                horizontalLineTo(158f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(42f)
                horizontalLineTo(110f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(42f)
                horizontalLineTo(62f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(214f)
                horizontalLineTo(98f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(214f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(214f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(24f)
                arcTo(6f, 6f, 0f, false, false, 200f, 18f)
                close()
                moveTo(62f, 54f)
                horizontalLineTo(194f)
                verticalLineTo(202f)
                horizontalLineTo(62f)
                close()
                moveToRelative(66f, 120f)
                arcToRelative(6f, 6f, 0f, false, false, 5.14f, -2.91f)
                lineToRelative(24f, -40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -6.18f)
                lineToRelative(-24f, -40f)
                arcToRelative(6f, 6f, 0f, false, false, -10.28f, 0f)
                lineToRelative(-24f, 40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 6.18f)
                lineToRelative(24f, 40f)
                arcTo(6f, 6f, 0f, false, false, 128f, 174f)
                close()
                moveToRelative(0f, -74.34f)
                lineTo(145f, 128f)
                lineToRelative(-17f, 28.34f)
                lineTo(111f, 128f)
                close()
            }
        }.build()
        return _Rug!!
    }

@Suppress("ObjectPropertyName")
private var _Rug: ImageVector? = null
