package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Equinixmetal: ImageVector
    get() {
        if (_Equinixmetal != null) {
            return _Equinixmetal!!
        }
        _Equinixmetal = ImageVector.Builder(
            name = "Equinixmetal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.399f, 7.789f)
                verticalLineToRelative(7.005f)
                lineToRelative(-1.599f, 0.56f)
                verticalLineTo(7.231f)
                lineTo(16f, 5.557f)
                verticalLineToRelative(11.472f)
                lineToRelative(-1.601f, 0.557f)
                verticalLineTo(4.996f)
                lineTo(12f, 4.16f)
                lineToRelative(-2.4f, 0.836f)
                verticalLineToRelative(12.59f)
                lineToRelative(-1.599f, -0.557f)
                verticalLineTo(5.557f)
                lineTo(3.2f, 7.232f)
                verticalLineToRelative(8.121f)
                lineToRelative(-1.599f, -0.56f)
                verticalLineTo(7.79f)
                lineTo(0f, 8.349f)
                verticalLineToRelative(7.582f)
                lineToRelative(4.801f, 1.676f)
                verticalLineToRelative(-9.24f)
                lineToRelative(1.6f, -0.558f)
                verticalLineToRelative(10.356f)
                lineTo(11.2f, 19.84f)
                verticalLineTo(6.133f)
                lineToRelative(0.8f, -0.28f)
                lineToRelative(0.8f, 0.28f)
                verticalLineToRelative(13.708f)
                lineToRelative(4.801f, -1.676f)
                verticalLineTo(7.809f)
                lineToRelative(1.599f, 0.558f)
                verticalLineToRelative(9.24f)
                lineTo(24f, 15.93f)
                verticalLineTo(8.349f)
                close()
            }
        }.build()
        return _Equinixmetal!!
    }

@Suppress("ObjectPropertyName")
private var _Equinixmetal: ImageVector? = null
