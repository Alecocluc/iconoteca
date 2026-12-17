package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hashicorp: ImageVector
    get() {
        if (_Hashicorp != null) {
            return _Hashicorp!!
        }
        _Hashicorp = ImageVector.Builder(
            name = "Hashicorp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.114f, 4.094f)
                lineTo(4.215f, 7.5f)
                verticalLineToRelative(13.09f)
                lineTo(0.666f, 18.542f)
                verticalLineTo(5.45f)
                lineTo(10.114f, 0f)
                verticalLineToRelative(4.094f)
                close()
                moveToRelative(3.772f, 13.37f)
                lineToRelative(3.549f, -2.049f)
                verticalLineTo(2.05f)
                lineTo(13.885f, 0f)
                verticalLineToRelative(10.426f)
                horizontalLineToRelative(-3.77f)
                verticalLineToRelative(-3.89f)
                lineTo(6.562f, 8.585f)
                verticalLineToRelative(13.357f)
                lineToRelative(3.551f, 2.054f)
                verticalLineTo(13.599f)
                horizontalLineToRelative(3.772f)
                verticalLineToRelative(3.865f)
                close()
                moveTo(19.783f, 3.41f)
                verticalLineTo(16.5f)
                lineToRelative(-5.897f, 3.405f)
                verticalLineTo(24f)
                lineToRelative(9.448f, -5.45f)
                verticalLineTo(5.458f)
                lineToRelative(-3.551f, -2.05f)
                close()
            }
        }.build()
        return _Hashicorp!!
    }

@Suppress("ObjectPropertyName")
private var _Hashicorp: ImageVector? = null
