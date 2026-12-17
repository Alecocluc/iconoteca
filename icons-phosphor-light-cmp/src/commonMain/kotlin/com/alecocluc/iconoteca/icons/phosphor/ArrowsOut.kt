package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowsOut: ImageVector
    get() {
        if (_ArrowsOut != null) {
            return _ArrowsOut!!
        }
        _ArrowsOut = ImageVector.Builder(
            name = "ArrowsOut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214f, 48f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(62.48f)
                lineToRelative(-45.76f, 45.76f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(193.52f, 54f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcTo(6f, 6f, 0f, false, true, 214f, 48f)
                close()
                moveTo(99.76f, 147.76f)
                lineTo(54f, 193.52f)
                verticalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(62.48f)
                lineToRelative(45.76f, -45.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                close()
                moveTo(208f, 154f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(33.52f)
                lineToRelative(-45.76f, -45.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(193.52f, 202f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(160f)
                arcTo(6f, 6f, 0f, false, false, 208f, 154f)
                close()
                moveTo(62.48f, 54f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(62.48f)
                lineToRelative(45.76f, 45.76f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
            }
        }.build()
        return _ArrowsOut!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOut: ImageVector? = null
