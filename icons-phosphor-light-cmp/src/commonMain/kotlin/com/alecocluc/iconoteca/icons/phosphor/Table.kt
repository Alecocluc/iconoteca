package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Table: ImageVector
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
                moveTo(224f, 50f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(6f, 6f, 0f, false, false, 224f, 50f)
                close()
                moveTo(38f, 110f)
                horizontalLineTo(82f)
                verticalLineToRelative(36f)
                horizontalLineTo(38f)
                close()
                moveToRelative(56f, 0f)
                horizontalLineTo(218f)
                verticalLineToRelative(36f)
                horizontalLineTo(94f)
                close()
                moveTo(218f, 62f)
                verticalLineTo(98f)
                horizontalLineTo(38f)
                verticalLineTo(62f)
                close()
                moveTo(38f, 192f)
                verticalLineTo(158f)
                horizontalLineTo(82f)
                verticalLineToRelative(36f)
                horizontalLineTo(40f)
                arcTo(2f, 2f, 0f, false, true, 38f, 192f)
                close()
                moveToRelative(178f, 2f)
                horizontalLineTo(94f)
                verticalLineTo(158f)
                horizontalLineTo(218f)
                verticalLineToRelative(34f)
                arcTo(2f, 2f, 0f, false, true, 216f, 194f)
                close()
            }
        }.build()
        return _Table!!
    }

@Suppress("ObjectPropertyName")
private var _Table: ImageVector? = null
