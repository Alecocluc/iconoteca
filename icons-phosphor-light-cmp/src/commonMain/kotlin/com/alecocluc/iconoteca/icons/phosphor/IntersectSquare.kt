package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.IntersectSquare: ImageVector
    get() {
        if (_IntersectSquare != null) {
            return _IntersectSquare!!
        }
        _IntersectSquare = ImageVector.Builder(
            name = "IntersectSquare",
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
                moveTo(46f, 154f)
                verticalLineTo(46f)
                horizontalLineTo(154f)
                verticalLineTo(90f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(58f)
                close()
                moveToRelative(56f, -43.52f)
                lineTo(145.52f, 154f)
                horizontalLineTo(102f)
                close()
                moveToRelative(52f, 35f)
                lineTo(110.48f, 102f)
                horizontalLineTo(154f)
                close()
                moveTo(210f, 210f)
                horizontalLineTo(102f)
                verticalLineTo(166f)
                horizontalLineToRelative(58f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(102f)
                horizontalLineToRelative(44f)
                close()
            }
        }.build()
        return _IntersectSquare!!
    }

@Suppress("ObjectPropertyName")
private var _IntersectSquare: ImageVector? = null
