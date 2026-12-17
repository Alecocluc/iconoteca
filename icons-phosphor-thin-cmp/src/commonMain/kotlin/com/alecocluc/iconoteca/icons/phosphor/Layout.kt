package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Layout: ImageVector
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
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveTo(40f, 52f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(44f)
                horizontalLineTo(36f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 40f, 52f)
                close()
                moveTo(36f, 200f)
                verticalLineTo(108f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(96f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 200f)
                close()
                moveToRelative(180f, 4f)
                horizontalLineTo(108f)
                verticalLineTo(108f)
                horizontalLineTo(220f)
                verticalLineToRelative(92f)
                arcTo(4f, 4f, 0f, false, true, 216f, 204f)
                close()
            }
        }.build()
        return _Layout!!
    }

@Suppress("ObjectPropertyName")
private var _Layout: ImageVector? = null
