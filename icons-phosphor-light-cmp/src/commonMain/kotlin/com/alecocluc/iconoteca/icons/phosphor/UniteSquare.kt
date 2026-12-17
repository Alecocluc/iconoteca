package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UniteSquare: ImageVector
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
                moveTo(216f, 90f)
                horizontalLineTo(166f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(90f)
                verticalLineToRelative(50f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(96f)
                arcTo(6f, 6f, 0f, false, false, 216f, 90f)
                close()
                moveTo(154.48f, 210f)
                lineTo(46f, 101.52f)
                verticalLineToRelative(-47f)
                lineTo(201.52f, 210f)
                close()
                moveTo(54.48f, 46f)
                horizontalLineToRelative(47f)
                lineTo(210f, 154.48f)
                verticalLineToRelative(47f)
                close()
                moveTo(210f, 137.52f)
                lineTo(174.48f, 102f)
                horizontalLineTo(210f)
                close()
                moveToRelative(-56f, -56f)
                lineTo(118.48f, 46f)
                horizontalLineTo(154f)
                close()
                moveToRelative(-108f, 37f)
                lineTo(81.52f, 154f)
                horizontalLineTo(46f)
                close()
                moveToRelative(56f, 56f)
                lineTo(137.52f, 210f)
                horizontalLineTo(102f)
                close()
            }
        }.build()
        return _UniteSquare!!
    }

@Suppress("ObjectPropertyName")
private var _UniteSquare: ImageVector? = null
