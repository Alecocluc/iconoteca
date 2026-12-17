package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Bed: ImageVector
    get() {
        if (_Bed != null) {
            return _Bed!!
        }
        _Bed = ImageVector.Builder(
            name = "Bed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 76f)
                horizontalLineTo(20f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(172f)
                horizontalLineTo(236f)
                verticalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(112f)
                arcTo(36f, 36f, 0f, false, false, 208f, 76f)
                close()
                moveTo(20f, 84f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(80f)
                horizontalLineTo(20f)
                close()
                moveToRelative(88f, 80f)
                verticalLineTo(84f)
                horizontalLineTo(208f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, 28f)
                verticalLineToRelative(52f)
                close()
            }
        }.build()
        return _Bed!!
    }

@Suppress("ObjectPropertyName")
private var _Bed: ImageVector? = null
