package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PianoKeys: ImageVector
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
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveTo(92f, 132f)
                verticalLineTo(52f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(80f)
                close()
                moveToRelative(52f, 24f)
                verticalLineToRelative(48f)
                horizontalLineTo(112f)
                verticalLineTo(156f)
                close()
                moveToRelative(20f, -24f)
                horizontalLineTo(140f)
                verticalLineTo(52f)
                horizontalLineToRelative(24f)
                close()
                moveTo(52f, 52f)
                horizontalLineTo(68f)
                verticalLineToRelative(92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(48f)
                horizontalLineTo(52f)
                close()
                moveTo(204f, 204f)
                horizontalLineTo(168f)
                verticalLineTo(156f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(52f)
                horizontalLineToRelative(16f)
                close()
            }
        }.build()
        return _PianoKeys!!
    }

@Suppress("ObjectPropertyName")
private var _PianoKeys: ImageVector? = null
