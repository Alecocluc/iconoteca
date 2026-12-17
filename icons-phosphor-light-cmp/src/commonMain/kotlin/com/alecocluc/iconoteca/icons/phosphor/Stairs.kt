package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Stairs: ImageVector
    get() {
        if (_Stairs != null) {
            return _Stairs!!
        }
        _Stairs = ImageVector.Builder(
            name = "Stairs",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 26f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 40f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 200f, 26f)
                close()
                moveTo(152f, 142f)
                horizontalLineToRelative(50f)
                verticalLineToRelative(28f)
                horizontalLineTo(110f)
                verticalLineTo(142f)
                close()
                moveToRelative(6f, -12f)
                verticalLineTo(102f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(28f)
                close()
                moveTo(56f, 38f)
                horizontalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(90f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(34f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(34f)
                horizontalLineTo(54f)
                verticalLineTo(40f)
                arcTo(2f, 2f, 0f, false, true, 56f, 38f)
                close()
                moveTo(200f, 218f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(182f)
                horizontalLineTo(202f)
                verticalLineToRelative(34f)
                arcTo(2f, 2f, 0f, false, true, 200f, 218f)
                close()
            }
        }.build()
        return _Stairs!!
    }

@Suppress("ObjectPropertyName")
private var _Stairs: ImageVector? = null
