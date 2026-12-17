package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Tray: ImageVector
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
                moveToRelative(0f, 16f)
                verticalLineTo(152f)
                horizontalLineToRelative(-28.7f)
                arcTo(15.86f, 15.86f, 0f, false, false, 168f, 156.69f)
                lineTo(148.69f, 176f)
                horizontalLineTo(107.31f)
                lineTo(88f, 156.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 76.69f, 152f)
                horizontalLineTo(48f)
                verticalLineTo(48f)
                close()
                moveToRelative(0f, 160f)
                horizontalLineTo(48f)
                verticalLineTo(168f)
                horizontalLineTo(76.69f)
                lineTo(96f, 187.31f)
                arcTo(15.86f, 15.86f, 0f, false, false, 107.31f, 192f)
                horizontalLineToRelative(41.38f)
                arcTo(15.86f, 15.86f, 0f, false, false, 160f, 187.31f)
                lineTo(179.31f, 168f)
                horizontalLineTo(208f)
                verticalLineToRelative(40f)
                close()
            }
        }.build()
        return _Tray!!
    }

@Suppress("ObjectPropertyName")
private var _Tray: ImageVector? = null
