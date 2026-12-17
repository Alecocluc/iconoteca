package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Xsplit: ImageVector
    get() {
        if (_Xsplit != null) {
            return _Xsplit!!
        }
        _Xsplit = ImageVector.Builder(
            name = "Xsplit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 19.5f)
                curveToRelative(-0.7f, -0.1f, -2.5f, -0.3f, -2.7f, -0.3f)
                curveToRelative(-0.1f, 0f, -2.8f, 2.3f, -4f, 3.399f)
                lineToRelative(-0.1f, 0.101f)
                curveToRelative(0.1f, -1.3f, 0.3f, -2.601f, 0.399f, -3.9f)
                curveTo(11.7f, 18.1f, 5.9f, 17.4f, 0f, 16.7f)
                verticalLineTo(1.5f)
                verticalLineToRelative(-0.2f)
                horizontalLineTo(0.3f)
                curveTo(0.9f, 1.4f, 22.9f, 3.9f, 24f, 4f)
                verticalLineToRelative(15.5f)
                close()
                moveToRelative(-2.6f, -2.6f)
                verticalLineTo(6.2f)
                curveTo(15.1f, 5.5f, 8.7f, 4.7f, 2.4f, 4f)
                verticalLineToRelative(10.6f)
                curveToRelative(6.3f, 0.8f, 12.7f, 1.5f, 19f, 2.3f)
                close()
            }
        }.build()
        return _Xsplit!!
    }

@Suppress("ObjectPropertyName")
private var _Xsplit: ImageVector? = null
