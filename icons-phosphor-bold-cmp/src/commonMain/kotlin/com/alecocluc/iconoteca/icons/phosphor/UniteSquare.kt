package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UniteSquare: ImageVector
    get() {
        if (_UniteSquare != null) {
            return _UniteSquare!!
        }
        _UniteSquare = ImageVector.Builder(
            name = "UniteSquare",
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
                verticalLineTo(96f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(84f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(160f)
                close()
                moveToRelative(-63f, 44f)
                lineTo(52f, 91f)
                verticalLineTo(69f)
                lineTo(187f, 204f)
                close()
                moveTo(69f, 52f)
                horizontalLineTo(91f)
                lineTo(204f, 165f)
                verticalLineTo(187f)
                close()
                moveToRelative(135f, 79f)
                lineToRelative(-23f, -23f)
                horizontalLineToRelative(23f)
                close()
                moveTo(148f, 75f)
                lineTo(125f, 52f)
                horizontalLineToRelative(23f)
                close()
                moveTo(52f, 125f)
                lineToRelative(23f, 23f)
                horizontalLineTo(52f)
                close()
                moveToRelative(56f, 56f)
                lineToRelative(23f, 23f)
                horizontalLineTo(108f)
                close()
            }
        }.build()
        return _UniteSquare!!
    }

@Suppress("ObjectPropertyName")
private var _UniteSquare: ImageVector? = null
