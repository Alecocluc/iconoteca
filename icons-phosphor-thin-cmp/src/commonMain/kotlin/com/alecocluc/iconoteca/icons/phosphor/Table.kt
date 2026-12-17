package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Table: ImageVector
    get() {
        if (_Table != null) {
            return _Table!!
        }
        _Table = ImageVector.Builder(
            name = "Table",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 52f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, false, 224f, 52f)
                close()
                moveTo(36f, 108f)
                horizontalLineTo(84f)
                verticalLineToRelative(40f)
                horizontalLineTo(36f)
                close()
                moveToRelative(56f, 0f)
                horizontalLineTo(220f)
                verticalLineToRelative(40f)
                horizontalLineTo(92f)
                close()
                moveTo(220f, 60f)
                verticalLineToRelative(40f)
                horizontalLineTo(36f)
                verticalLineTo(60f)
                close()
                moveTo(36f, 192f)
                verticalLineTo(156f)
                horizontalLineTo(84f)
                verticalLineToRelative(40f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 192f)
                close()
                moveToRelative(180f, 4f)
                horizontalLineTo(92f)
                verticalLineTo(156f)
                horizontalLineTo(220f)
                verticalLineToRelative(36f)
                arcTo(4f, 4f, 0f, false, true, 216f, 196f)
                close()
            }
        }.build()
        return _Table!!
    }

@Suppress("ObjectPropertyName")
private var _Table: ImageVector? = null
