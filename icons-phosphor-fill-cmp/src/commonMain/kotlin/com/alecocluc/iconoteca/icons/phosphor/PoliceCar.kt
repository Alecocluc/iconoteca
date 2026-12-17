package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PoliceCar: ImageVector
    get() {
        if (_PoliceCar != null) {
            return _PoliceCar!!
        }
        _PoliceCar = ImageVector.Builder(
            name = "PoliceCar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(104f)
                arcTo(8f, 8f, 0f, false, true, 96f, 32f)
                close()
                moveToRelative(152f, 88f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(192f)
                horizontalLineTo(80f)
                verticalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(128f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(27.36f)
                lineTo(54.75f, 64.06f)
                arcTo(16f, 16f, 0f, false, true, 68.64f, 56f)
                horizontalLineTo(187.36f)
                arcToRelative(16f, 16f, 0f, false, true, 13.89f, 8.06f)
                lineTo(228.64f, 112f)
                horizontalLineTo(240f)
                arcTo(8f, 8f, 0f, false, true, 248f, 120f)
                close()
                moveTo(88f, 152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 88f, 152f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, false, 200f, 152f)
                close()
            }
        }.build()
        return _PoliceCar!!
    }

@Suppress("ObjectPropertyName")
private var _PoliceCar: ImageVector? = null
