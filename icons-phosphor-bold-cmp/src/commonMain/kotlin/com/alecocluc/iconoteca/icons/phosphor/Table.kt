package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Table: ImageVector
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
                moveTo(224f, 44f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 56f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 224f, 44f)
                close()
                moveTo(44f, 116f)
                horizontalLineTo(76f)
                verticalLineToRelative(24f)
                horizontalLineTo(44f)
                close()
                moveToRelative(56f, 0f)
                horizontalLineTo(212f)
                verticalLineToRelative(24f)
                horizontalLineTo(100f)
                close()
                moveTo(212f, 68f)
                verticalLineTo(92f)
                horizontalLineTo(44f)
                verticalLineTo(68f)
                close()
                moveTo(44f, 164f)
                horizontalLineTo(76f)
                verticalLineToRelative(24f)
                horizontalLineTo(44f)
                close()
                moveToRelative(56f, 24f)
                verticalLineTo(164f)
                horizontalLineTo(212f)
                verticalLineToRelative(24f)
                close()
            }
        }.build()
        return _Table!!
    }

@Suppress("ObjectPropertyName")
private var _Table: ImageVector? = null
