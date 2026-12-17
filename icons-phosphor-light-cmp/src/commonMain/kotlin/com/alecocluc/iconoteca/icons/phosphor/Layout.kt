package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Layout: ImageVector
    get() {
        if (_Layout != null) {
            return _Layout!!
        }
        _Layout = ImageVector.Builder(
            name = "Layout",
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
                moveTo(40f, 54f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(98f)
                horizontalLineTo(38f)
                verticalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 40f, 54f)
                close()
                moveTo(38f, 200f)
                verticalLineTo(110f)
                horizontalLineTo(98f)
                verticalLineToRelative(92f)
                horizontalLineTo(40f)
                arcTo(2f, 2f, 0f, false, true, 38f, 200f)
                close()
                moveToRelative(178f, 2f)
                horizontalLineTo(110f)
                verticalLineTo(110f)
                horizontalLineTo(218f)
                verticalLineToRelative(90f)
                arcTo(2f, 2f, 0f, false, true, 216f, 202f)
                close()
            }
        }.build()
        return _Layout!!
    }

@Suppress("ObjectPropertyName")
private var _Layout: ImageVector? = null
