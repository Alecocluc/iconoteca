package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlechat: ImageVector
    get() {
        if (_Googlechat != null) {
            return _Googlechat!!
        }
        _Googlechat = ImageVector.Builder(
            name = "Googlechat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.637f, 0f)
                curveTo(0.733f, 0f, 0f, 0.733f, 0f, 1.637f)
                verticalLineToRelative(16.5f)
                curveToRelative(0f, 0.904f, 0.733f, 1.636f, 1.637f, 1.636f)
                horizontalLineToRelative(3.955f)
                verticalLineToRelative(3.323f)
                curveToRelative(0f, 0.804f, 0.97f, 1.207f, 1.539f, 0.638f)
                lineToRelative(3.963f, -3.96f)
                horizontalLineToRelative(11.27f)
                curveToRelative(0.903f, 0f, 1.636f, -0.733f, 1.636f, -1.637f)
                verticalLineTo(5.592f)
                lineTo(18.408f, 0f)
                close()
                moveToRelative(3.955f, 5.592f)
                horizontalLineToRelative(12.816f)
                verticalLineToRelative(8.59f)
                horizontalLineTo(8.455f)
                lineToRelative(-2.863f, 2.863f)
                close()
            }
        }.build()
        return _Googlechat!!
    }

@Suppress("ObjectPropertyName")
private var _Googlechat: ImageVector? = null
