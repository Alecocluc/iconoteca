package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Awwwards: ImageVector
    get() {
        if (_Awwwards != null) {
            return _Awwwards!!
        }
        _Awwwards = ImageVector.Builder(
            name = "Awwwards",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.72f, 5.6f)
                lineToRelative(-2.24f, 8.68f)
                lineToRelative(-2.12f, -8.68f)
                horizontalLineTo(7.47f)
                lineToRelative(-2.12f, 8.68f)
                lineTo(3.11f, 5.6f)
                horizontalLineTo(0f)
                lineToRelative(4.01f, 12.65f)
                horizontalLineToRelative(2.74f)
                lineToRelative(2.17f, -8.18f)
                lineToRelative(2.16f, 8.18f)
                horizontalLineToRelative(2.74f)
                lineTo(17.83f, 5.6f)
                close()
                moveToRelative(5.1f, 10.7f)
                curveToRelative(0f, 1.2f, 0.9f, 2.1f, 2.09f, 2.1f)
                curveToRelative(1.2f, 0f, 2.09f, -0.9f, 2.09f, -2.1f)
                reflectiveCurveToRelative(-0.9f, -2.12f, -2.1f, -2.12f)
                curveToRelative(-1.19f, 0f, -2.08f, 0.9f, -2.08f, 2.11f)
            }
        }.build()
        return _Awwwards!!
    }

@Suppress("ObjectPropertyName")
private var _Awwwards: ImageVector? = null
