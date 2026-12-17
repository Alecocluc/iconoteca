package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Scan: ImageVector
    get() {
        if (_Scan != null) {
            return _Scan!!
        }
        _Scan = ImageVector.Builder(
            name = "Scan",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 40f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(46f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcTo(6f, 6f, 0f, false, true, 222f, 40f)
                close()
                moveTo(80f, 210f)
                horizontalLineTo(46f)
                verticalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(136f, -40f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(34f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(176f)
                arcTo(6f, 6f, 0f, false, false, 216f, 170f)
                close()
                moveTo(40f, 86f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(46f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(80f)
                arcTo(6f, 6f, 0f, false, false, 40f, 86f)
                close()
                moveToRelative(128f, 96f)
                horizontalLineTo(88f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(88f)
                arcTo(14f, 14f, 0f, false, true, 88f, 74f)
                horizontalLineToRelative(80f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                verticalLineToRelative(80f)
                arcTo(14f, 14f, 0f, false, true, 168f, 182f)
                close()
                moveToRelative(2f, -94f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(88f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(80f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(80f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _Scan!!
    }

@Suppress("ObjectPropertyName")
private var _Scan: ImageVector? = null
