package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TrashSimple: ImageVector
    get() {
        if (_TrashSimple != null) {
            return _TrashSimple!!
        }
        _TrashSimple = ImageVector.Builder(
            name = "TrashSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 50f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(50f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(62f)
                horizontalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(194f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(62f)
                horizontalLineTo(194f)
                close()
                moveTo(82f, 24f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(88f)
                arcTo(6f, 6f, 0f, false, true, 82f, 24f)
                close()
            }
        }.build()
        return _TrashSimple!!
    }

@Suppress("ObjectPropertyName")
private var _TrashSimple: ImageVector? = null
