package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PianoKeys: ImageVector
    get() {
        if (_PianoKeys != null) {
            return _PianoKeys!!
        }
        _PianoKeys = ImageVector.Builder(
            name = "PianoKeys",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(88f, 208f)
                horizontalLineTo(48f)
                verticalLineTo(48f)
                horizontalLineTo(72f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(64f, 0f)
                horizontalLineTo(104f)
                verticalLineTo(152f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(48f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(56f, 0f)
                horizontalLineTo(168f)
                verticalLineTo(152f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(48f)
                horizontalLineToRelative(24f)
                verticalLineTo(208f)
                close()
            }
        }.build()
        return _PianoKeys!!
    }

@Suppress("ObjectPropertyName")
private var _PianoKeys: ImageVector? = null
