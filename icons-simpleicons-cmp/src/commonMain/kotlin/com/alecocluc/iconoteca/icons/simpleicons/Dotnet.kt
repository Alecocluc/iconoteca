package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Dotnet: ImageVector
    get() {
        if (_Dotnet != null) {
            return _Dotnet!!
        }
        _Dotnet = ImageVector.Builder(
            name = "Dotnet",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 8.77f)
                horizontalLineToRelative(-2.468f)
                verticalLineToRelative(7.565f)
                horizontalLineToRelative(-1.425f)
                verticalLineTo(8.77f)
                horizontalLineToRelative(-2.462f)
                verticalLineTo(7.53f)
                horizontalLineTo(24f)
                close()
                moveToRelative(-6.852f, 7.565f)
                horizontalLineToRelative(-4.821f)
                verticalLineTo(7.53f)
                horizontalLineToRelative(4.63f)
                verticalLineToRelative(1.24f)
                horizontalLineToRelative(-3.205f)
                verticalLineToRelative(2.494f)
                horizontalLineToRelative(2.953f)
                verticalLineToRelative(1.234f)
                horizontalLineToRelative(-2.953f)
                verticalLineToRelative(2.604f)
                horizontalLineToRelative(3.396f)
                close()
                moveToRelative(-6.708f, 0f)
                horizontalLineTo(8.882f)
                lineTo(4.78f, 9.863f)
                arcToRelative(2.896f, 2.896f, 0f, false, true, -0.258f, -0.51f)
                horizontalLineToRelative(-0.036f)
                curveToRelative(0.032f, 0.189f, 0.048f, 0.592f, 0.048f, 1.21f)
                verticalLineToRelative(5.772f)
                horizontalLineTo(3.157f)
                verticalLineTo(7.53f)
                horizontalLineToRelative(1.659f)
                lineToRelative(3.965f, 6.32f)
                curveToRelative(0.167f, 0.261f, 0.275f, 0.442f, 0.323f, 0.54f)
                horizontalLineToRelative(0.024f)
                curveToRelative(-0.04f, -0.233f, -0.06f, -0.629f, -0.06f, -1.185f)
                verticalLineTo(7.529f)
                horizontalLineToRelative(1.372f)
                close()
                moveToRelative(-8.703f, -0.693f)
                arcToRelative(0.868f, 0.829f, 0f, false, true, -0.869f, 0.829f)
                arcToRelative(0.868f, 0.829f, 0f, false, true, -0.868f, -0.83f)
                arcToRelative(0.868f, 0.829f, 0f, false, true, 0.868f, -0.828f)
                arcToRelative(0.868f, 0.829f, 0f, false, true, 0.869f, 0.829f)
                close()
            }
        }.build()
        return _Dotnet!!
    }

@Suppress("ObjectPropertyName")
private var _Dotnet: ImageVector? = null
