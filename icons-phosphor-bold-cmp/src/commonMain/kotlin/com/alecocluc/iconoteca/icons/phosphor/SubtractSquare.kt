package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SubtractSquare: ImageVector
    get() {
        if (_SubtractSquare != null) {
            return _SubtractSquare!!
        }
        _SubtractSquare = ImageVector.Builder(
            name = "SubtractSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 160f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(172f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 40f)
                verticalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(84f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(160f)
                close()
                moveToRelative(-63f, 44f)
                lineToRelative(-32f, -32f)
                horizontalLineTo(155f)
                lineToRelative(32f, 32f)
                close()
                moveToRelative(7f, -49f)
                verticalLineTo(133f)
                lineToRelative(32f, 32f)
                verticalLineTo(187f)
                close()
                moveToRelative(32f, -24f)
                lineToRelative(-23f, -23f)
                horizontalLineToRelative(23f)
                close()
                moveTo(52f, 52f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(52f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(44f)
                horizontalLineTo(52f)
                close()
                moveToRelative(56f, 129f)
                lineToRelative(23f, 23f)
                horizontalLineTo(108f)
                close()
            }
        }.build()
        return _SubtractSquare!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractSquare: ImageVector? = null
