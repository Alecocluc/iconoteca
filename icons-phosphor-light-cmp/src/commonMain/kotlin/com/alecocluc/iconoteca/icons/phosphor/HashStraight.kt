package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HashStraight: ImageVector
    get() {
        if (_HashStraight != null) {
            return _HashStraight!!
        }
        _HashStraight = ImageVector.Builder(
            name = "HashStraight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 154f)
                horizontalLineTo(166f)
                verticalLineTo(102f)
                horizontalLineToRelative(50f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(166f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(90f)
                horizontalLineTo(102f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(90f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(90f)
                verticalLineToRelative(52f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(90f)
                verticalLineToRelative(50f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(166f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(50f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(166f)
                horizontalLineToRelative(50f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-114f, 0f)
                verticalLineTo(102f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(52f)
                close()
            }
        }.build()
        return _HashStraight!!
    }

@Suppress("ObjectPropertyName")
private var _HashStraight: ImageVector? = null
