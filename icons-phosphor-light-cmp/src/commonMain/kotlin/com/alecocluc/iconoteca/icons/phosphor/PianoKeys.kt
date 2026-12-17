package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PianoKeys: ImageVector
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
                moveTo(208f, 34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveTo(78f, 46f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(92f)
                horizontalLineTo(78f)
                close()
                moveToRelative(34f, 104f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(46f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(98f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(60f)
                horizontalLineTo(102f)
                verticalLineTo(150f)
                close()
                moveToRelative(38f, -12f)
                verticalLineTo(46f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(92f)
                close()
                moveTo(46f, 208f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(66f)
                verticalLineToRelative(98f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(90f)
                verticalLineToRelative(60f)
                horizontalLineTo(48f)
                arcTo(2f, 2f, 0f, false, true, 46f, 208f)
                close()
                moveToRelative(164f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(166f)
                verticalLineTo(150f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(46f)
                horizontalLineToRelative(18f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _PianoKeys!!
    }

@Suppress("ObjectPropertyName")
private var _PianoKeys: ImageVector? = null
