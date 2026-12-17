package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Keras: ImageVector
    get() {
        if (_Keras != null) {
            return _Keras!!
        }
        _Keras = ImageVector.Builder(
            name = "Keras",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 0f)
                horizontalLineTo(0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                close()
                moveTo(8.45f, 5.16f)
                lineToRelative(0.2f, 0.17f)
                verticalLineToRelative(6.24f)
                lineToRelative(6.46f, -6.45f)
                horizontalLineToRelative(1.96f)
                lineToRelative(0.2f, 0.4f)
                lineToRelative(-5.14f, 5.1f)
                lineToRelative(5.47f, 7.94f)
                lineToRelative(-0.2f, 0.3f)
                horizontalLineToRelative(-1.94f)
                lineToRelative(-4.65f, -6.88f)
                lineToRelative(-2.16f, 2.08f)
                verticalLineToRelative(4.6f)
                lineToRelative(-0.19f, 0.2f)
                horizontalLineTo(7f)
                lineToRelative(-0.2f, -0.2f)
                verticalLineTo(5.33f)
                lineToRelative(0.17f, -0.17f)
                horizontalLineToRelative(1.48f)
                close()
            }
        }.build()
        return _Keras!!
    }

@Suppress("ObjectPropertyName")
private var _Keras: ImageVector? = null
