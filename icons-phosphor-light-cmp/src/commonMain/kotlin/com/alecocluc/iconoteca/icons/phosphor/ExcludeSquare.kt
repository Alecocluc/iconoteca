package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ExcludeSquare: ImageVector
    get() {
        if (_ExcludeSquare != null) {
            return _ExcludeSquare!!
        }
        _ExcludeSquare = ImageVector.Builder(
            name = "ExcludeSquare",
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
                moveTo(162.48f, 210f)
                lineToRelative(-44f, -44f)
                horizontalLineToRelative(39f)
                lineToRelative(44f, 44f)
                close()
                moveTo(46f, 54.48f)
                lineToRelative(44f, 44f)
                verticalLineToRelative(39f)
                lineToRelative(-44f, -44f)
                close()
                moveTo(93.52f, 46f)
                lineToRelative(44f, 44f)
                horizontalLineToRelative(-39f)
                lineToRelative(-44f, -44f)
                close()
                moveTo(102f, 154f)
                verticalLineTo(102f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(52f)
                close()
                moveToRelative(64f, 3.52f)
                verticalLineToRelative(-39f)
                lineToRelative(44f, 44f)
                verticalLineToRelative(39f)
                close()
                moveToRelative(44f, -12f)
                lineTo(166.48f, 102f)
                horizontalLineTo(210f)
                close()
                moveToRelative(-56f, -56f)
                lineTo(110.48f, 46f)
                horizontalLineTo(154f)
                close()
                moveToRelative(-108f, 21f)
                lineTo(89.52f, 154f)
                horizontalLineTo(46f)
                close()
                moveToRelative(56f, 56f)
                lineTo(145.52f, 210f)
                horizontalLineTo(102f)
                close()
            }
        }.build()
        return _ExcludeSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ExcludeSquare: ImageVector? = null
