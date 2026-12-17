package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Bed: ImageVector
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
                moveTo(208f, 74f)
                horizontalLineTo(22f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(174f)
                horizontalLineTo(234f)
                verticalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(112f)
                arcTo(38f, 38f, 0f, false, false, 208f, 74f)
                close()
                moveTo(22f, 86f)
                horizontalLineTo(98f)
                verticalLineToRelative(76f)
                horizontalLineTo(22f)
                close()
                moveToRelative(88f, 76f)
                verticalLineTo(86f)
                horizontalLineToRelative(98f)
                arcToRelative(26f, 26f, 0f, false, true, 26f, 26f)
                verticalLineToRelative(50f)
                close()
            }
        }.build()
        return _Bed!!
    }

@Suppress("ObjectPropertyName")
private var _Bed: ImageVector? = null
