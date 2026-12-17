package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PencilSimpleLine: ImageVector
    get() {
        if (_PencilSimpleLine != null) {
            return _PencilSimpleLine!!
        }
        _PencilSimpleLine = ImageVector.Builder(
            name = "PencilSimpleLine",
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
                moveTo(91f, 204f)
                horizontalLineTo(52f)
                verticalLineTo(165f)
                lineToRelative(84f, -84f)
                lineToRelative(39f, 39f)
                close()
                moveTo(192f, 103f)
                lineTo(153f, 64f)
                lineToRelative(18.34f, -18.34f)
                lineToRelative(39f, 39f)
                close()
            }
        }.build()
        return _PencilSimpleLine!!
    }

@Suppress("ObjectPropertyName")
private var _PencilSimpleLine: ImageVector? = null
