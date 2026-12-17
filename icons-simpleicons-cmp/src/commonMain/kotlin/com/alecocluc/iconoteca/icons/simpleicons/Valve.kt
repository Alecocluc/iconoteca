package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Valve: ImageVector
    get() {
        if (_Valve != null) {
            return _Valve!!
        }
        _Valve = ImageVector.Builder(
            name = "Valve",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 8.579f)
                verticalLineToRelative(6.842f)
                horizontalLineToRelative(24f)
                verticalLineTo(8.58f)
                close()
                moveToRelative(1.8f, 1.415f)
                horizontalLineToRelative(0.793f)
                lineToRelative(0.776f, 3.044f)
                lineToRelative(0.76f, -3.044f)
                horizontalLineToRelative(0.836f)
                lineToRelative(-1.227f, 4.029f)
                horizontalLineTo(3f)
                close()
                moveToRelative(5.488f, 0f)
                horizontalLineToRelative(1.084f)
                lineToRelative(1.145f, 4.034f)
                horizontalLineToRelative(-0.814f)
                lineToRelative(-0.27f, -1.007f)
                horizontalLineTo(7.228f)
                reflectiveCurveToRelative(-0.21f, 0.81f, -0.254f, 0.99f)
                curveToRelative(-0.242f, 0.017f, -0.83f, 0f, -0.83f, 0f)
                close()
                moveToRelative(4.184f, 0f)
                horizontalLineToRelative(0.792f)
                verticalLineToRelative(3.352f)
                horizontalLineToRelative(1.69f)
                verticalLineToRelative(0.677f)
                horizontalLineToRelative(-2.482f)
                close()
                moveToRelative(3.45f, 0f)
                horizontalLineToRelative(0.816f)
                lineToRelative(0.776f, 3.005f)
                lineToRelative(0.754f, -3.005f)
                horizontalLineToRelative(0.815f)
                lineToRelative(-1.222f, 4.034f)
                horizontalLineToRelative(-0.716f)
                close()
                moveToRelative(4.828f, 0f)
                horizontalLineToRelative(1.69f)
                verticalLineToRelative(0.522f)
                horizontalLineToRelative(-1.084f)
                verticalLineToRelative(0.584f)
                horizontalLineToRelative(0.99f)
                verticalLineToRelative(0.523f)
                horizontalLineToRelative(-0.99f)
                verticalLineToRelative(0.6f)
                horizontalLineToRelative(1.084f)
                verticalLineToRelative(0.523f)
                horizontalLineToRelative(-1.69f)
                close()
                moveToRelative(-11.902f, 0.68f)
                lineToRelative(-0.426f, 1.702f)
                horizontalLineToRelative(0.89f)
                close()
            }
        }.build()
        return _Valve!!
    }

@Suppress("ObjectPropertyName")
private var _Valve: ImageVector? = null
