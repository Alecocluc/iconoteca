package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Netflix: ImageVector
    get() {
        if (_Netflix != null) {
            return _Netflix!!
        }
        _Netflix = ImageVector.Builder(
            name = "Netflix",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(5.398f, 0f)
                lineToRelative(8.348f, 23.602f)
                curveToRelative(2.346f, 0.059f, 4.856f, 0.398f, 4.856f, 0.398f)
                lineTo(10.113f, 0f)
                horizontalLineTo(5.398f)
                close()
                moveToRelative(8.489f, 0f)
                verticalLineToRelative(9.172f)
                lineToRelative(4.715f, 13.33f)
                verticalLineTo(0f)
                horizontalLineToRelative(-4.715f)
                close()
                moveTo(5.398f, 1.5f)
                verticalLineTo(24f)
                curveToRelative(1.873f, -0.225f, 2.81f, -0.312f, 4.715f, -0.398f)
                verticalLineTo(14.83f)
                lineTo(5.398f, 1.5f)
                close()
            }
        }.build()
        return _Netflix!!
    }

@Suppress("ObjectPropertyName")
private var _Netflix: ImageVector? = null
