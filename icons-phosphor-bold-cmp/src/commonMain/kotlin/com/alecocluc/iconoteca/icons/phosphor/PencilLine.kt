package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PencilLine: ImageVector
    get() {
        if (_PencilLine != null) {
            return _PencilLine!!
        }
        _PencilLine = ImageVector.Builder(
            name = "PencilLine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.15f, 70.54f)
                lineTo(185.46f, 25.86f)
                arcToRelative(20f, 20f, 0f, false, false, -28.28f, 0f)
                lineTo(33.86f, 149.17f)
                arcTo(19.86f, 19.86f, 0f, false, false, 28f, 163.31f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(125f)
                lineTo(230.15f, 98.83f)
                arcTo(20f, 20f, 0f, false, false, 230.15f, 70.54f)
                close()
                moveTo(136f, 81f)
                lineToRelative(11f, 11f)
                lineTo(76f, 163f)
                lineTo(65f, 152f)
                close()
                moveTo(52f, 204f)
                verticalLineTo(173f)
                lineToRelative(15.52f, 15.51f)
                horizontalLineToRelative(0f)
                lineTo(83f, 204f)
                close()
                moveToRelative(52f, -13f)
                lineTo(93f, 180f)
                lineToRelative(71f, -71f)
                lineToRelative(11f, 11f)
                close()
                moveToRelative(88f, -88f)
                lineTo(153f, 64f)
                lineToRelative(18.34f, -18.34f)
                lineToRelative(39f, 39f)
                close()
            }
        }.build()
        return _PencilLine!!
    }

@Suppress("ObjectPropertyName")
private var _PencilLine: ImageVector? = null
