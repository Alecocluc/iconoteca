package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Headphones: ImageVector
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
                moveTo(201.89f, 62.66f)
                arcTo(103.43f, 103.43f, 0f, false, false, 128.79f, 32f)
                horizontalLineTo(128f)
                arcTo(104f, 104f, 0f, false, false, 24f, 136f)
                verticalLineToRelative(56f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(64f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(152f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(40.36f)
                arcTo(88f, 88f, 0f, false, true, 128f, 48f)
                horizontalLineToRelative(0.67f)
                arcToRelative(87.71f, 87.71f, 0f, false, true, 87f, 80f)
                horizontalLineTo(192f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, 24f)
                verticalLineToRelative(40f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineToRelative(16f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(136f)
                arcTo(103.41f, 103.41f, 0f, false, false, 201.89f, 62.66f)
                close()
                moveTo(64f, 144f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(144f)
                close()
                moveToRelative(152f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(24f)
                close()
            }
        }.build()
        return _Headphones!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones: ImageVector? = null
