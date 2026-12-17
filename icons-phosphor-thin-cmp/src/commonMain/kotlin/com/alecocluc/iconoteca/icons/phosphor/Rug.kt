package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Rug: ImageVector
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
                moveTo(200f, 20f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(44f)
                horizontalLineTo(156f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(108f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(60f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(212f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(212f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(212f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(24f)
                arcTo(4f, 4f, 0f, false, false, 200f, 20f)
                close()
                moveTo(60f, 52f)
                horizontalLineTo(196f)
                verticalLineTo(204f)
                horizontalLineTo(60f)
                close()
                moveToRelative(68f, 120f)
                arcToRelative(4f, 4f, 0f, false, false, 3.43f, -1.94f)
                lineToRelative(24f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -4.12f)
                lineToRelative(-24f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, -6.86f, 0f)
                lineToRelative(-24f, 40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 4.12f)
                lineToRelative(24f, 40f)
                arcTo(4f, 4f, 0f, false, false, 128f, 172f)
                close()
                moveToRelative(0f, -76.23f)
                lineTo(147.33f, 128f)
                lineTo(128f, 160.23f)
                lineTo(108.67f, 128f)
                close()
            }
        }.build()
        return _Rug!!
    }

@Suppress("ObjectPropertyName")
private var _Rug: ImageVector? = null
