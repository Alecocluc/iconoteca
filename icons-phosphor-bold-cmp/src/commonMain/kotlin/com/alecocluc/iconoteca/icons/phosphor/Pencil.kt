package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Pencil: ImageVector
    get() {
        if (_Pencil != null) {
            return _Pencil!!
        }
        _Pencil = ImageVector.Builder(
            name = "Pencil",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.14f, 70.54f)
                lineTo(185.46f, 25.85f)
                arcToRelative(20f, 20f, 0f, false, false, -28.29f, 0f)
                lineTo(33.86f, 149.17f)
                arcTo(19.85f, 19.85f, 0f, false, false, 28f, 163.31f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(92.69f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 14.14f, -5.86f)
                lineTo(230.14f, 98.82f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -28.28f)
                close()
                moveTo(93f, 180f)
                lineToRelative(71f, -71f)
                lineToRelative(11f, 11f)
                lineToRelative(-71f, 71f)
                close()
                moveTo(76f, 163f)
                lineTo(65f, 152f)
                lineToRelative(71f, -71f)
                lineToRelative(11f, 11f)
                close()
                moveTo(52f, 173f)
                lineToRelative(15.51f, 15.51f)
                horizontalLineToRelative(0f)
                lineTo(83f, 204f)
                horizontalLineTo(52f)
                close()
                moveTo(192f, 103f)
                lineTo(153f, 64f)
                lineToRelative(18.34f, -18.34f)
                lineToRelative(39f, 39f)
                close()
            }
        }.build()
        return _Pencil!!
    }

@Suppress("ObjectPropertyName")
private var _Pencil: ImageVector? = null
