package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.Box2: ImageVector
    get() {
        if (_Box2 != null) {
            return _Box2!!
        }
        _Box2 = ImageVector.Builder(
            name = "Box2",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, 0.4f)
                lineTo(0.1f, 4.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.1f, 0.3f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.1f, -0.3f)
                lineTo(13.05f, 0.4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, -0.4f)
                close()
                moveTo(15f, 4.667f)
                verticalLineTo(5f)
                horizontalLineTo(1f)
                verticalLineToRelative(-0.333f)
                lineTo(1.5f, 4f)
                horizontalLineToRelative(6f)
                verticalLineTo(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _Box2!!
    }

@Suppress("ObjectPropertyName")
private var _Box2: ImageVector? = null
