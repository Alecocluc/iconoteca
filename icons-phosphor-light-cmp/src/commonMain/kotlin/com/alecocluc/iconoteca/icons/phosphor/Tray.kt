package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Tray: ImageVector
    get() {
        if (_Tray != null) {
            return _Tray!!
        }
        _Tray = ImageVector.Builder(
            name = "Tray",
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
                moveTo(48f, 46f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(154f)
                horizontalLineTo(179.31f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -9.9f, 4.1f)
                lineTo(150.1f, 177.41f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, 0.59f)
                horizontalLineTo(107.31f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, -0.58f)
                lineTo(86.59f, 158.1f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -9.9f, -4.1f)
                horizontalLineTo(46f)
                verticalLineTo(48f)
                arcTo(2f, 2f, 0f, false, true, 48f, 46f)
                close()
                moveTo(208f, 210f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(166f)
                horizontalLineTo(76.69f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.58f)
                lineTo(97.41f, 185.9f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 9.9f, 4.1f)
                horizontalLineToRelative(41.38f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 9.9f, -4.1f)
                lineToRelative(19.31f, -19.31f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, -0.59f)
                horizontalLineTo(210f)
                verticalLineToRelative(42f)
                arcTo(2f, 2f, 0f, false, true, 208f, 210f)
                close()
            }
        }.build()
        return _Tray!!
    }

@Suppress("ObjectPropertyName")
private var _Tray: ImageVector? = null
