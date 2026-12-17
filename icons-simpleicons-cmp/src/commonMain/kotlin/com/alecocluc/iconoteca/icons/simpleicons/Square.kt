package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Square: ImageVector
    get() {
        if (_Square != null) {
            return _Square!!
        }
        _Square = ImageVector.Builder(
            name = "Square",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.01f, 0f)
                arcTo(4.01f, 4.01f, 0f, false, false, 0f, 4.01f)
                verticalLineToRelative(15.98f)
                curveToRelative(0f, 2.21f, 1.8f, 4f, 4.01f, 4.01f)
                horizontalLineToRelative(15.98f)
                curveTo(22.2f, 24f, 24f, 22.2f, 24f, 19.99f)
                verticalLineTo(4f)
                arcTo(4.01f, 4.01f, 0f, false, false, 19.99f, 0f)
                horizontalLineTo(4f)
                close()
                moveToRelative(1.62f, 4.36f)
                horizontalLineToRelative(12.74f)
                curveToRelative(0.7f, 0f, 1.26f, 0.57f, 1.26f, 1.27f)
                verticalLineToRelative(12.74f)
                curveToRelative(0f, 0.7f, -0.56f, 1.27f, -1.26f, 1.27f)
                horizontalLineTo(5.63f)
                curveToRelative(-0.7f, 0f, -1.26f, -0.57f, -1.26f, -1.27f)
                verticalLineTo(5.63f)
                arcToRelative(1.27f, 1.27f, 0f, false, true, 1.26f, -1.27f)
                close()
                moveToRelative(3.83f, 4.35f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, -0.73f, 0.73f)
                verticalLineToRelative(5.09f)
                curveToRelative(0f, 0.4f, 0.32f, 0.72f, 0.72f, 0.72f)
                horizontalLineToRelative(5.1f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, 0.73f, -0.72f)
                verticalLineTo(9.44f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, -0.73f, -0.73f)
                horizontalLineToRelative(-5.1f)
                close()
            }
        }.build()
        return _Square!!
    }

@Suppress("ObjectPropertyName")
private var _Square: ImageVector? = null
