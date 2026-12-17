package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Rug: ImageVector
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
                moveTo(200f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(36f)
                horizontalLineTo(164f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(36f)
                horizontalLineTo(116f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(36f)
                horizontalLineTo(68f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(220f)
                horizontalLineTo(92f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(220f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(220f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(24f)
                arcTo(12f, 12f, 0f, false, false, 200f, 12f)
                close()
                moveTo(68f, 60f)
                horizontalLineTo(188f)
                verticalLineTo(196f)
                horizontalLineTo(68f)
                close()
                moveToRelative(60f, 120f)
                arcToRelative(12f, 12f, 0f, false, false, 10.29f, -5.83f)
                lineToRelative(24f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -12.34f)
                lineToRelative(-24f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, -20.58f, 0f)
                lineToRelative(-24f, 40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 12.34f)
                lineToRelative(24f, 40f)
                arcTo(12f, 12f, 0f, false, false, 128f, 180f)
                close()
                moveToRelative(0f, -68.68f)
                lineTo(138f, 128f)
                lineToRelative(-10f, 16.68f)
                lineTo(118f, 128f)
                close()
            }
        }.build()
        return _Rug!!
    }

@Suppress("ObjectPropertyName")
private var _Rug: ImageVector? = null
