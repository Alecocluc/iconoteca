package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UserRectangle: ImageVector
    get() {
        if (_UserRectangle != null) {
            return _UserRectangle!!
        }
        _UserRectangle = ImageVector.Builder(
            name = "UserRectangle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 42f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 216f, 42f)
                close()
                moveTo(94f, 120f)
                arcToRelative(34f, 34f, 0f, true, true, 34f, 34f)
                arcTo(34f, 34f, 0f, false, true, 94f, 120f)
                close()
                moveTo(69.21f, 202f)
                arcToRelative(66f, 66f, 0f, false, true, 117.58f, 0f)
                close()
                moveTo(218f, 200f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(200f)
                arcToRelative(78.18f, 78.18f, 0f, false, false, -46.55f, -43.71f)
                arcToRelative(46f, 46f, 0f, true, false, -50.9f, 0f)
                arcTo(78.18f, 78.18f, 0f, false, false, 56f, 202f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _UserRectangle!!
    }

@Suppress("ObjectPropertyName")
private var _UserRectangle: ImageVector? = null
