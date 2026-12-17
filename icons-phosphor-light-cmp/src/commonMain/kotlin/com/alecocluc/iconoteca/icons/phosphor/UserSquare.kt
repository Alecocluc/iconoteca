package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UserSquare: ImageVector
    get() {
        if (_UserSquare != null) {
            return _UserSquare!!
        }
        _UserSquare = ImageVector.Builder(
            name = "UserSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveTo(94f, 120f)
                arcToRelative(34f, 34f, 0f, true, true, 34f, 34f)
                arcTo(34f, 34f, 0f, false, true, 94f, 120f)
                close()
                moveTo(65.77f, 210f)
                arcToRelative(66.43f, 66.43f, 0f, false, true, 20.77f, -29.36f)
                arcToRelative(66f, 66f, 0f, false, true, 82.92f, 0f)
                arcTo(66.43f, 66.43f, 0f, false, true, 190.23f, 210f)
                close()
                moveTo(210f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-5.17f)
                arcToRelative(77.85f, 77.85f, 0f, false, false, -49.38f, -51.71f)
                arcToRelative(46f, 46f, 0f, true, false, -50.9f, 0f)
                arcTo(77.85f, 77.85f, 0f, false, false, 53.17f, 210f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _UserSquare!!
    }

@Suppress("ObjectPropertyName")
private var _UserSquare: ImageVector? = null
