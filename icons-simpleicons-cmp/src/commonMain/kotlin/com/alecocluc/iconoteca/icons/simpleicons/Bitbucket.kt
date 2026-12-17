package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bitbucket: ImageVector
    get() {
        if (_Bitbucket != null) {
            return _Bitbucket!!
        }
        _Bitbucket = ImageVector.Builder(
            name = "Bitbucket",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.778f, 1.213f)
                arcToRelative(0.768f, 0.768f, 0f, false, false, -0.768f, 0.892f)
                lineToRelative(3.263f, 19.81f)
                curveToRelative(0.084f, 0.5f, 0.515f, 0.868f, 1.022f, 0.873f)
                horizontalLineTo(19.95f)
                arcToRelative(0.772f, 0.772f, 0f, false, false, 0.77f, -0.646f)
                lineToRelative(3.27f, -20.03f)
                arcToRelative(0.768f, 0.768f, 0f, false, false, -0.768f, -0.891f)
                close()
                moveTo(14.52f, 15.53f)
                horizontalLineTo(9.522f)
                lineTo(8.17f, 8.466f)
                horizontalLineToRelative(7.561f)
                close()
            }
        }.build()
        return _Bitbucket!!
    }

@Suppress("ObjectPropertyName")
private var _Bitbucket: ImageVector? = null
