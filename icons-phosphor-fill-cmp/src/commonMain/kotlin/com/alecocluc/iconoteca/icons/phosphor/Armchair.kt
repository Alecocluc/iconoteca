package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Armchair: ImageVector
    get() {
        if (_Armchair != null) {
            return _Armchair!!
        }
        _Armchair = ImageVector.Builder(
            name = "Armchair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 84.11f)
                verticalLineTo(72f)
                arcTo(40f, 40f, 0f, false, true, 80f, 32f)
                horizontalLineToRelative(96f)
                arcToRelative(40f, 40f, 0f, false, true, 40f, 40f)
                verticalLineTo(84.11f)
                arcTo(3.92f, 3.92f, 0f, false, true, 212f, 88f)
                horizontalLineToRelative(0f)
                arcToRelative(44.07f, 44.07f, 0f, false, false, -43.26f, 36f)
                horizontalLineTo(87.26f)
                arcTo(44.07f, 44.07f, 0f, false, false, 44f, 88f)
                horizontalLineToRelative(0f)
                arcTo(3.92f, 3.92f, 0f, false, true, 40f, 84.11f)
                close()
                moveTo(212f, 104f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, 28f)
                verticalLineToRelative(36f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(140f)
                horizontalLineTo(88f)
                verticalLineToRelative(28f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(132f)
                arcToRelative(28f, 28f, 0f, true, false, -32f, 27.71f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(159.71f)
                arcTo(28f, 28f, 0f, false, false, 212f, 104f)
                close()
            }
        }.build()
        return _Armchair!!
    }

@Suppress("ObjectPropertyName")
private var _Armchair: ImageVector? = null
