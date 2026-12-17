package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mdnwebdocs: ImageVector
    get() {
        if (_Mdnwebdocs != null) {
            return _Mdnwebdocs!!
        }
        _Mdnwebdocs = ImageVector.Builder(
            name = "Mdnwebdocs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.538f, 1.1f)
                lineToRelative(-6.745f, 21.8f)
                horizontalLineToRelative(-2.77f)
                lineTo(18.77f, 1.1f)
                close()
                moveTo(24f, 1.1f)
                verticalLineToRelative(21.8f)
                horizontalLineToRelative(-2.462f)
                verticalLineTo(1.1f)
                close()
                moveToRelative(-12f, 0f)
                verticalLineToRelative(21.8f)
                horizontalLineTo(9.538f)
                verticalLineTo(1.1f)
                close()
                moveToRelative(-2.462f, 0f)
                lineTo(2.77f, 22.9f)
                horizontalLineTo(0f)
                lineTo(6.746f, 1.1f)
                close()
            }
        }.build()
        return _Mdnwebdocs!!
    }

@Suppress("ObjectPropertyName")
private var _Mdnwebdocs: ImageVector? = null
