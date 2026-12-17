package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Notepad: ImageVector
    get() {
        if (_Notepad != null) {
            return _Notepad!!
        }
        _Notepad = ImageVector.Builder(
            name = "Notepad",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(166f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(64f)
                arcTo(6f, 6f, 0f, false, true, 166f, 128f)
                close()
                moveToRelative(-6f, 26f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(214f, 48f)
                verticalLineTo(200f)
                arcToRelative(30f, 30f, 0f, false, true, -30f, 30f)
                horizontalLineTo(72f)
                arcToRelative(30f, 30f, 0f, false, true, -30f, -30f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, true, 56f, 34f)
                horizontalLineTo(74f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(34f)
                horizontalLineToRelative(36f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(34f)
                horizontalLineToRelative(36f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(34f)
                horizontalLineToRelative(18f)
                arcTo(14f, 14f, 0f, false, true, 214f, 48f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(182f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(46f)
                horizontalLineTo(134f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(46f)
                horizontalLineTo(86f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(46f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(200f)
                arcToRelative(18f, 18f, 0f, false, false, 18f, 18f)
                horizontalLineTo(184f)
                arcToRelative(18f, 18f, 0f, false, false, 18f, -18f)
                close()
            }
        }.build()
        return _Notepad!!
    }

@Suppress("ObjectPropertyName")
private var _Notepad: ImageVector? = null
