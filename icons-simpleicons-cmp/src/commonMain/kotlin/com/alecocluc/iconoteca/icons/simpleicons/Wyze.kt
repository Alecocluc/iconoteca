package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wyze: ImageVector
    get() {
        if (_Wyze != null) {
            return _Wyze!!
        }
        _Wyze = ImageVector.Builder(
            name = "Wyze",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.475f, 13.171f)
                lineTo(7.3f, 9.469f)
                horizontalLineToRelative(0.974f)
                lineTo(5.779f, 14.53f)
                horizontalLineToRelative(-0.608f)
                lineToRelative(-1.034f, -2.082f)
                lineToRelative(-1.034f, 2.082f)
                horizontalLineToRelative(-0.609f)
                lineTo(0f, 9.469f)
                horizontalLineToRelative(0.973f)
                lineToRelative(1.826f, 3.673f)
                lineToRelative(0.851f, -1.706f)
                lineToRelative(-0.973f, -1.967f)
                horizontalLineToRelative(0.973f)
                lineToRelative(1.825f, 3.702f)
                close()
                moveToRelative(8.457f, -3.702f)
                lineToRelative(-2.251f, 3.442f)
                verticalLineToRelative(1.591f)
                horizontalLineToRelative(-0.882f)
                verticalLineToRelative(-1.591f)
                lineTo(8.517f, 9.469f)
                horizontalLineToRelative(1.034f)
                lineToRelative(1.673f, 2.545f)
                lineToRelative(1.673f, -2.545f)
                horizontalLineToRelative(1.035f)
                close()
                moveToRelative(5.444f, 4.194f)
                horizontalLineTo(24f)
                verticalLineToRelative(0.867f)
                horizontalLineToRelative(-4.624f)
                verticalLineToRelative(-0.867f)
                close()
                moveToRelative(0f, -4.194f)
                horizontalLineTo(24f)
                verticalLineToRelative(0.868f)
                horizontalLineToRelative(-4.624f)
                verticalLineToRelative(-0.868f)
                close()
                moveToRelative(0f, 2.083f)
                horizontalLineTo(24f)
                verticalLineToRelative(0.867f)
                horizontalLineToRelative(-4.624f)
                verticalLineToRelative(-0.867f)
                close()
                moveToRelative(-0.273f, -2.083f)
                lineToRelative(-3.438f, 4.223f)
                horizontalLineToRelative(3.133f)
                verticalLineToRelative(0.838f)
                horizontalLineTo(13.84f)
                lineToRelative(3.407f, -4.222f)
                horizontalLineToRelative(-3.042f)
                verticalLineToRelative(-0.839f)
                horizontalLineToRelative(4.898f)
                close()
            }
        }.build()
        return _Wyze!!
    }

@Suppress("ObjectPropertyName")
private var _Wyze: ImageVector? = null
