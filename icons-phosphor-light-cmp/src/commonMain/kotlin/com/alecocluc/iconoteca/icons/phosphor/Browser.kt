package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Browser: ImageVector
    get() {
        if (_Browser != null) {
            return _Browser!!
        }
        _Browser = ImageVector.Builder(
            name = "Browser",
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
                verticalLineTo(90f)
                horizontalLineTo(38f)
                verticalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 40f, 54f)
                close()
                moveTo(216f, 202f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(102f)
                horizontalLineTo(218f)
                verticalLineToRelative(98f)
                arcTo(2f, 2f, 0f, false, true, 216f, 202f)
                close()
            }
        }.build()
        return _Browser!!
    }

@Suppress("ObjectPropertyName")
private var _Browser: ImageVector? = null
