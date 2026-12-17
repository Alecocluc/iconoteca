package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rabbitmq: ImageVector
    get() {
        if (_Rabbitmq != null) {
            return _Rabbitmq!!
        }
        _Rabbitmq = ImageVector.Builder(
            name = "Rabbitmq",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.035f, 9.601f)
                horizontalLineToRelative(-7.677f)
                arcToRelative(0.956f, 0.956f, 0f, false, true, -0.962f, -0.962f)
                verticalLineTo(0.962f)
                arcToRelative(0.956f, 0.956f, 0f, false, false, -0.962f, -0.956f)
                horizontalLineTo(10.56f)
                arcToRelative(0.956f, 0.956f, 0f, false, false, -0.962f, 0.956f)
                verticalLineTo(8.64f)
                arcToRelative(0.956f, 0.956f, 0f, false, true, -0.962f, 0.962f)
                horizontalLineTo(5.762f)
                arcToRelative(0.956f, 0.956f, 0f, false, true, -0.961f, -0.962f)
                verticalLineTo(0.962f)
                arcTo(0.956f, 0.956f, 0f, false, false, 3.839f, 0f)
                horizontalLineTo(0.959f)
                arcToRelative(0.956f, 0.956f, 0f, false, false, -0.956f, 0.962f)
                verticalLineToRelative(22.076f)
                arcTo(0.956f, 0.956f, 0f, false, false, 0.965f, 24f)
                horizontalLineToRelative(22.07f)
                arcToRelative(0.956f, 0.956f, 0f, false, false, 0.962f, -0.962f)
                verticalLineTo(10.58f)
                arcToRelative(0.956f, 0.956f, 0f, false, false, -0.962f, -0.98f)
                close()
                moveToRelative(-3.86f, 8.152f)
                arcToRelative(1.437f, 1.437f, 0f, false, true, -1.437f, 1.443f)
                horizontalLineToRelative(-1.924f)
                arcToRelative(1.437f, 1.437f, 0f, false, true, -1.436f, -1.443f)
                verticalLineToRelative(-1.917f)
                arcToRelative(1.437f, 1.437f, 0f, false, true, 1.436f, -1.443f)
                horizontalLineToRelative(1.924f)
                arcToRelative(1.437f, 1.437f, 0f, false, true, 1.437f, 1.443f)
                close()
            }
        }.build()
        return _Rabbitmq!!
    }

@Suppress("ObjectPropertyName")
private var _Rabbitmq: ImageVector? = null
