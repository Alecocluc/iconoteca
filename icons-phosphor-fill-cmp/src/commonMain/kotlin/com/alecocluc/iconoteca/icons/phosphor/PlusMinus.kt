package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PlusMinus: ImageVector
    get() {
        if (_PlusMinus != null) {
            return _PlusMinus!!
        }
        _PlusMinus = ImageVector.Builder(
            name = "PlusMinus",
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
                moveTo(56f, 96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(80f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(88f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(104f)
                horizontalLineTo(64f)
                arcTo(8f, 8f, 0f, false, true, 56f, 96f)
                close()
                moveToRelative(24f, 96f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                lineToRelative(96f, -96f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineToRelative(-96f, 96f)
                arcTo(8f, 8f, 0f, false, true, 80f, 192f)
                close()
                moveToRelative(112f, -8f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _PlusMinus!!
    }

@Suppress("ObjectPropertyName")
private var _PlusMinus: ImageVector? = null
