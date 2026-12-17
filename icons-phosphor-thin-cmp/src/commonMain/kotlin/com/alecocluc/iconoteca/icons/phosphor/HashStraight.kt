package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HashStraight: ImageVector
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
                moveTo(216f, 156f)
                horizontalLineTo(164f)
                verticalLineTo(100f)
                horizontalLineToRelative(52f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(164f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(92f)
                horizontalLineTo(100f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(92f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(92f)
                verticalLineToRelative(56f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(92f)
                verticalLineToRelative(52f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(164f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(52f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(164f)
                horizontalLineToRelative(52f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-116f, 0f)
                verticalLineTo(100f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(56f)
                close()
            }
        }.build()
        return _HashStraight!!
    }

@Suppress("ObjectPropertyName")
private var _HashStraight: ImageVector? = null
