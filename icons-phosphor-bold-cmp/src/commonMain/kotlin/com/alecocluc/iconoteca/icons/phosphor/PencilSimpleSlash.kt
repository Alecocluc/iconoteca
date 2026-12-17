package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PencilSimpleSlash: ImageVector
    get() {
        if (_PencilSimpleSlash != null) {
            return _PencilSimpleSlash!!
        }
        _PencilSimpleSlash = ImageVector.Builder(
            name = "PencilSimpleSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(56.88f, 31.93f)
                arcTo(12f, 12f, 0f, true, false, 39.12f, 48.07f)
                lineToRelative(45.64f, 50.2f)
                lineToRelative(-50.9f, 50.9f)
                arcTo(19.86f, 19.86f, 0f, false, false, 28f, 163.31f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(92.69f)
                arcToRelative(19.85f, 19.85f, 0f, false, false, 14.14f, -5.86f)
                lineToRelative(47.43f, -47.42f)
                lineToRelative(44.87f, 49.35f)
                arcToRelative(12f, 12f, 0f, true, false, 17.76f, -16.14f)
                close()
                moveTo(91f, 204f)
                horizontalLineTo(52f)
                verticalLineTo(165f)
                lineToRelative(48.92f, -48.92f)
                lineToRelative(37.18f, 40.89f)
                close()
                moveTo(230.15f, 70.54f)
                lineTo(185.46f, 25.86f)
                arcToRelative(20f, 20f, 0f, false, false, -28.28f, 0f)
                lineToRelative(-36f, 36f)
                arcToRelative(12f, 12f, 0f, false, false, 14.55f, 18.82f)
                lineTo(175f, 120f)
                lineToRelative(-0.54f, 0.53f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, 17f)
                lineToRelative(38.67f, -38.67f)
                arcTo(20f, 20f, 0f, false, false, 230.15f, 70.54f)
                close()
                moveTo(192f, 103f)
                lineTo(153f, 64f)
                lineToRelative(18.34f, -18.34f)
                lineToRelative(39f, 39f)
                close()
            }
        }.build()
        return _PencilSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PencilSimpleSlash: ImageVector? = null
