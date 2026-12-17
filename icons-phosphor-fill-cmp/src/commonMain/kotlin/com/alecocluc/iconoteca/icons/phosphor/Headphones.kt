package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Headphones: ImageVector
    get() {
        if (_Headphones != null) {
            return _Headphones!!
        }
        _Headphones = ImageVector.Builder(
            name = "Headphones",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 136f)
                verticalLineToRelative(56f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(192f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineTo(152f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, -24f)
                horizontalLineToRelative(23.65f)
                arcToRelative(87.71f, 87.71f, 0f, false, false, -87f, -80f)
                horizontalLineTo(128f)
                arcToRelative(88f, 88f, 0f, false, false, -87.64f, 80f)
                horizontalLineTo(64f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                verticalLineToRelative(40f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(48f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineTo(136f)
                arcTo(104.11f, 104.11f, 0f, false, true, 201.89f, 62.66f)
                arcTo(103.41f, 103.41f, 0f, false, true, 232f, 136f)
                close()
            }
        }.build()
        return _Headphones!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones: ImageVector? = null
