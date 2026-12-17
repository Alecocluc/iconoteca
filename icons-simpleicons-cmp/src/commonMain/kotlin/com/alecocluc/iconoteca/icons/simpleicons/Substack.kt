package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Substack: ImageVector
    get() {
        if (_Substack != null) {
            return _Substack!!
        }
        _Substack = ImageVector.Builder(
            name = "Substack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.539f, 8.242f)
                horizontalLineTo(1.46f)
                verticalLineTo(5.406f)
                horizontalLineToRelative(21.08f)
                verticalLineToRelative(2.836f)
                close()
                moveTo(1.46f, 10.812f)
                verticalLineTo(24f)
                lineTo(12f, 18.11f)
                lineTo(22.54f, 24f)
                verticalLineTo(10.812f)
                horizontalLineTo(1.46f)
                close()
                moveTo(22.54f, 0f)
                horizontalLineTo(1.46f)
                verticalLineToRelative(2.836f)
                horizontalLineToRelative(21.08f)
                verticalLineTo(0f)
                close()
            }
        }.build()
        return _Substack!!
    }

@Suppress("ObjectPropertyName")
private var _Substack: ImageVector? = null
