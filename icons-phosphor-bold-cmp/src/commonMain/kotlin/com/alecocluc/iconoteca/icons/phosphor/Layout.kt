package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Layout: ImageVector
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
                moveTo(216f, 36f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 56f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveToRelative(-4f, 24f)
                verticalLineTo(92f)
                horizontalLineTo(44f)
                verticalLineTo(60f)
                close()
                moveTo(44f, 116f)
                horizontalLineTo(92f)
                verticalLineToRelative(80f)
                horizontalLineTo(44f)
                close()
                moveToRelative(72f, 80f)
                verticalLineTo(116f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(80f)
                close()
            }
        }.build()
        return _Layout!!
    }

@Suppress("ObjectPropertyName")
private var _Layout: ImageVector? = null
