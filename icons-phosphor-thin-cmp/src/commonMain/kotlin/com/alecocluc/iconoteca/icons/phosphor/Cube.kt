package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Cube: ImageVector
    get() {
        if (_Cube != null) {
            return _Cube!!
        }
        _Cube = ImageVector.Builder(
            name = "Cube",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.76f, 69.66f)
                lineToRelative(-88f, -48.18f)
                arcToRelative(12f, 12f, 0f, false, false, -11.52f, 0f)
                lineToRelative(-88f, 48.18f)
                arcTo(12f, 12f, 0f, false, false, 28f, 80.18f)
                verticalLineToRelative(95.64f)
                arcToRelative(12f, 12f, 0f, false, false, 6.24f, 10.52f)
                lineToRelative(88f, 48.18f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, 11.52f, 0f)
                lineToRelative(88f, -48.18f)
                arcTo(12f, 12f, 0f, false, false, 228f, 175.82f)
                verticalLineTo(80.18f)
                arcTo(12f, 12f, 0f, false, false, 221.76f, 69.66f)
                close()
                moveTo(126.08f, 28.5f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 3.84f, 0f)
                lineTo(216.67f, 76f)
                lineTo(128f, 124.52f)
                lineTo(39.33f, 76f)
                close()
                moveToRelative(-88f, 150.83f)
                arcTo(4f, 4f, 0f, false, true, 36f, 175.82f)
                verticalLineTo(83.29f)
                lineToRelative(88f, 48.16f)
                verticalLineToRelative(94.91f)
                close()
                moveToRelative(179.84f, 0f)
                lineToRelative(-85.92f, 47f)
                verticalLineTo(131.45f)
                lineToRelative(88f, -48.16f)
                verticalLineToRelative(92.53f)
                arcTo(4f, 4f, 0f, false, true, 217.92f, 179.32f)
                close()
            }
        }.build()
        return _Cube!!
    }

@Suppress("ObjectPropertyName")
private var _Cube: ImageVector? = null
