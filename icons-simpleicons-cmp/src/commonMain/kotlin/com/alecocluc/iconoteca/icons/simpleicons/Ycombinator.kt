package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ycombinator: ImageVector
    get() {
        if (_Ycombinator != null) {
            return _Ycombinator!!
        }
        _Ycombinator = ImageVector.Builder(
            name = "Ycombinator",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 24f)
                verticalLineTo(0f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                horizontalLineTo(0f)
                close()
                moveTo(6.951f, 5.896f)
                lineToRelative(4.112f, 7.708f)
                verticalLineToRelative(5.064f)
                horizontalLineToRelative(1.583f)
                verticalLineToRelative(-4.972f)
                lineToRelative(4.148f, -7.799f)
                horizontalLineToRelative(-1.749f)
                lineToRelative(-2.457f, 4.875f)
                curveToRelative(-0.372f, 0.745f, -0.688f, 1.434f, -0.688f, 1.434f)
                reflectiveCurveToRelative(-0.297f, -0.708f, -0.651f, -1.434f)
                lineTo(8.831f, 5.896f)
                horizontalLineToRelative(-1.88f)
                close()
            }
        }.build()
        return _Ycombinator!!
    }

@Suppress("ObjectPropertyName")
private var _Ycombinator: ImageVector? = null
