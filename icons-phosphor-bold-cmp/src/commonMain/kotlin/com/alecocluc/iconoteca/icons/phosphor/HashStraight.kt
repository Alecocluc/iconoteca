package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HashStraight: ImageVector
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
                moveTo(216f, 148f)
                horizontalLineTo(172f)
                verticalLineTo(108f)
                horizontalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(172f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(84f)
                horizontalLineTo(108f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(84f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(84f)
                verticalLineToRelative(40f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(84f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(172f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(172f)
                horizontalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-108f, 0f)
                verticalLineTo(108f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(40f)
                close()
            }
        }.build()
        return _HashStraight!!
    }

@Suppress("ObjectPropertyName")
private var _HashStraight: ImageVector? = null
