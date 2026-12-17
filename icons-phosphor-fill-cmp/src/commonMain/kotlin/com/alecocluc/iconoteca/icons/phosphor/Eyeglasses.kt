package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Eyeglasses: ImageVector
    get() {
        if (_Eyeglasses != null) {
            return _Eyeglasses!!
        }
        _Eyeglasses = ImageVector.Builder(
            name = "Eyeglasses",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 72f)
                verticalLineToRelative(92f)
                arcToRelative(44f, 44f, 0f, false, true, -87.81f, 4f)
                horizontalLineTo(111.81f)
                arcTo(44f, 44f, 0f, false, true, 24f, 164f)
                verticalLineTo(72f)
                arcTo(32f, 32f, 0f, false, true, 56f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                arcTo(16f, 16f, 0f, false, false, 40f, 72f)
                verticalLineToRelative(58.08f)
                arcTo(44f, 44f, 0f, false, true, 110.32f, 152f)
                horizontalLineToRelative(35.36f)
                arcTo(44f, 44f, 0f, false, true, 216f, 130.08f)
                verticalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcTo(32f, 32f, 0f, false, true, 232f, 72f)
                close()
            }
        }.build()
        return _Eyeglasses!!
    }

@Suppress("ObjectPropertyName")
private var _Eyeglasses: ImageVector? = null
