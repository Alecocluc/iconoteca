package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Tray: ImageVector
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
                moveToRelative(-4f, 24f)
                verticalLineToRelative(92f)
                horizontalLineTo(179.31f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, -14.14f, 5.86f)
                lineTo(147f, 168f)
                horizontalLineTo(109f)
                lineTo(90.83f, 149.86f)
                arcTo(19.86f, 19.86f, 0f, false, false, 76.69f, 144f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                close()
                moveTo(52f, 204f)
                verticalLineTo(168f)
                horizontalLineTo(75f)
                lineToRelative(18.14f, 18.14f)
                arcTo(19.86f, 19.86f, 0f, false, false, 107.31f, 192f)
                horizontalLineToRelative(41.38f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 14.14f, -5.86f)
                lineTo(181f, 168f)
                horizontalLineToRelative(23f)
                verticalLineToRelative(36f)
                close()
            }
        }.build()
        return _Tray!!
    }

@Suppress("ObjectPropertyName")
private var _Tray: ImageVector? = null
