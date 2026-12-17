package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Eightsleep: ImageVector
    get() {
        if (_Eightsleep != null) {
            return _Eightsleep!!
        }
        _Eightsleep = ImageVector.Builder(
            name = "Eightsleep",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.847f, 7.28f)
                verticalLineTo(4.105f)
                arcTo(4.104f, 4.104f, 0f, false, false, 15.745f, 0f)
                horizontalLineTo(8.258f)
                arcToRelative(4.104f, 4.104f, 0f, false, false, -4.105f, 4.102f)
                verticalLineToRelative(3.183f)
                arcToRelative(4.092f, 4.092f, 0f, false, false, 2.415f, 3.738f)
                verticalLineToRelative(0.588f)
                arcToRelative(4.102f, 4.102f, 0f, false, false, -2.415f, 3.738f)
                verticalLineToRelative(4.546f)
                arcTo(4.104f, 4.104f, 0f, false, false, 8.255f, 24f)
                horizontalLineToRelative(7.488f)
                arcToRelative(4.104f, 4.104f, 0f, false, false, 4.104f, -4.104f)
                verticalLineToRelative(-4.553f)
                arcToRelative(4.102f, 4.102f, 0f, false, false, -2.415f, -3.738f)
                verticalLineToRelative(-0.587f)
                arcToRelative(4.102f, 4.102f, 0f, false, false, 2.415f, -3.738f)
                close()
                moveTo(8.451f, 5.126f)
                curveToRelative(0f, -0.818f, 0.662f, -1.482f, 1.48f, -1.483f)
                horizontalLineToRelative(4.133f)
                curveToRelative(0.819f, 0f, 1.483f, 0.663f, 1.483f, 1.482f)
                verticalLineToRelative(1.991f)
                curveToRelative(0f, 0.819f, -0.664f, 1.482f, -1.483f, 1.482f)
                horizontalLineTo(9.93f)
                arcToRelative(1.482f, 1.482f, 0f, false, true, -1.482f, -1.482f)
                lineToRelative(0.003f, -1.99f)
                close()
                moveToRelative(7.1f, 13.732f)
                curveToRelative(0f, 0.818f, -0.664f, 1.482f, -1.483f, 1.482f)
                horizontalLineTo(9.93f)
                arcToRelative(1.482f, 1.482f, 0f, false, true, -1.482f, -1.482f)
                verticalLineToRelative(-2.752f)
                curveToRelative(0f, -0.819f, 0.664f, -1.483f, 1.482f, -1.483f)
                horizontalLineToRelative(4.134f)
                curveToRelative(0.819f, 0f, 1.483f, 0.664f, 1.483f, 1.483f)
                lineToRelative(0.003f, 2.752f)
                close()
            }
        }.build()
        return _Eightsleep!!
    }

@Suppress("ObjectPropertyName")
private var _Eightsleep: ImageVector? = null
