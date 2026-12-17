package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Perspective: ImageVector
    get() {
        if (_Perspective != null) {
            return _Perspective!!
        }
        _Perspective = ImageVector.Builder(
            name = "Perspective",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 122f)
                horizontalLineTo(222f)
                verticalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -16.5f, -13.77f)
                lineTo(45.5f, 63.32f)
                arcTo(14f, 14f, 0f, false, false, 34f, 77.09f)
                verticalLineTo(122f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(34f)
                verticalLineToRelative(44.91f)
                arcToRelative(14f, 14f, 0f, false, false, 11.5f, 13.77f)
                lineToRelative(160f, 29.09f)
                arcTo(14.2f, 14.2f, 0f, false, false, 208f, 222f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(134f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(46f, 77.09f)
                arcToRelative(2f, 2f, 0f, false, true, 1.64f, -2f)
                lineToRelative(160f, -29.1f)
                lineToRelative(0.37f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(74f)
                horizontalLineTo(46f)
                close()
                moveTo(210f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -0.72f, 1.53f)
                arcToRelative(2f, 2f, 0f, false, true, -1.64f, 0.44f)
                lineToRelative(-160f, -29.1f)
                arcToRelative(2f, 2f, 0f, false, true, -1.64f, -2f)
                verticalLineTo(134f)
                horizontalLineTo(210f)
                close()
            }
        }.build()
        return _Perspective!!
    }

@Suppress("ObjectPropertyName")
private var _Perspective: ImageVector? = null
