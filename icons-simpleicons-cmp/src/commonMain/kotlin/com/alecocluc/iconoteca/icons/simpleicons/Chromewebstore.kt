package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Chromewebstore: ImageVector
    get() {
        if (_Chromewebstore != null) {
            return _Chromewebstore!!
        }
        _Chromewebstore = ImageVector.Builder(
            name = "Chromewebstore",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 1.637f)
                verticalLineToRelative(19.09f)
                curveToRelative(0f, 0.9f, 0.736f, 1.636f, 1.636f, 1.636f)
                horizontalLineToRelative(0.131f)
                arcToRelative(10.4f, 10.4f, 0f, false, true, -0.13f, -1.636f)
                arcToRelative(10.3f, 10.3f, 0f, false, true, 1.667f, -5.64f)
                lineToRelative(4.202f, 7.276f)
                horizontalLineToRelative(1.128f)
                arcTo(3.77f, 3.77f, 0f, false, true, 12f, 16.958f)
                arcToRelative(3.77f, 3.77f, 0f, false, true, 3.366f, 5.406f)
                horizontalLineToRelative(1.048f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, -1.587f, -5.406f)
                horizontalLineToRelative(6.83f)
                arcToRelative(10.34f, 10.34f, 0f, false, true, 0.577f, 5.406f)
                horizontalLineToRelative(0.13f)
                curveToRelative(0.9f, 0f, 1.636f, -0.737f, 1.636f, -1.637f)
                verticalLineTo(1.637f)
                close()
                moveToRelative(9.273f, 2.181f)
                horizontalLineToRelative(5.454f)
                arcToRelative(1.09f, 1.09f, 0f, true, true, 0f, 2.182f)
                horizontalLineTo(9.273f)
                arcToRelative(1.09f, 1.09f, 0f, true, true, 0f, -2.182f)
                moveTo(12f, 10.364f)
                arcToRelative(10.36f, 10.36f, 0f, false, true, 9.233f, 5.652f)
                horizontalLineTo(12f)
                arcToRelative(4.71f, 4.71f, 0f, false, false, -4.677f, 4.149f)
                lineTo(3.91f, 14.25f)
                arcTo(10.34f, 10.34f, 0f, false, true, 12f, 10.364f)
            }
        }.build()
        return _Chromewebstore!!
    }

@Suppress("ObjectPropertyName")
private var _Chromewebstore: ImageVector? = null
