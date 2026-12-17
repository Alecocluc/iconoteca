package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CheckSquare: ImageVector
    get() {
        if (_CheckSquare != null) {
            return _CheckSquare!!
        }
        _CheckSquare = ImageVector.Builder(
            name = "CheckSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172.24f, 99.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-56f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(112f, 151.51f)
                lineToRelative(51.76f, -51.75f)
                arcTo(6f, 6f, 0f, false, true, 172.24f, 99.76f)
                close()
                moveTo(222f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, true, 48f, 34f)
                horizontalLineTo(208f)
                arcTo(14f, 14f, 0f, false, true, 222f, 48f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _CheckSquare!!
    }

@Suppress("ObjectPropertyName")
private var _CheckSquare: ImageVector? = null
