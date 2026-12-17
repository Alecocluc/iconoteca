package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Thanos: ImageVector
    get() {
        if (_Thanos != null) {
            return _Thanos!!
        }
        _Thanos = ImageVector.Builder(
            name = "Thanos",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(16.998f)
                arcTo(7.002f, 7.002f, 0f, false, false, 24f, 16.998f)
                verticalLineTo(0f)
                close()
                moveToRelative(18.707f, 15.129f)
                horizontalLineToRelative(0.896f)
                verticalLineToRelative(0.895f)
                horizontalLineToRelative(-0.896f)
                close()
                moveToRelative(-0.281f, -3.857f)
                horizontalLineToRelative(1.455f)
                verticalLineToRelative(1.456f)
                horizontalLineToRelative(-1.455f)
                close()
                moveToRelative(-0.224f, -3.801f)
                horizontalLineToRelative(1.903f)
                verticalLineToRelative(1.905f)
                horizontalLineToRelative(-1.903f)
                close()
                moveToRelative(-3.073f, 11.234f)
                horizontalLineToRelative(0.895f)
                verticalLineToRelative(0.896f)
                horizontalLineToRelative(-0.896f)
                close()
                moveToRelative(-0.28f, -3.902f)
                horizontalLineToRelative(1.456f)
                verticalLineToRelative(1.457f)
                horizontalLineToRelative(-1.456f)
                close()
                moveToRelative(-0.224f, -3.755f)
                horizontalLineToRelative(1.906f)
                verticalLineToRelative(1.904f)
                horizontalLineToRelative(-1.904f)
                close()
                moveToRelative(0.224f, -1.897f)
                verticalLineTo(7.696f)
                horizontalLineToRelative(1.456f)
                verticalLineTo(9.15f)
                close()
                moveToRelative(-6.874f, 9.554f)
                horizontalLineToRelative(0.896f)
                verticalLineToRelative(0.896f)
                horizontalLineToRelative(-0.896f)
                close()
                moveToRelative(-0.28f, -3.856f)
                horizontalLineToRelative(1.456f)
                verticalLineToRelative(1.454f)
                horizontalLineTo(7.695f)
                close()
                moveToRelative(0.28f, -2.401f)
                verticalLineToRelative(-0.896f)
                horizontalLineToRelative(0.896f)
                verticalLineToRelative(0.896f)
                close()
                moveToRelative(-0.28f, -4.752f)
                horizontalLineToRelative(1.456f)
                verticalLineTo(9.15f)
                horizontalLineTo(7.695f)
                close()
                moveTo(4.4f, 18.706f)
                horizontalLineToRelative(0.897f)
                verticalLineToRelative(0.895f)
                horizontalLineToRelative(-0.897f)
                close()
                moveToRelative(0f, -3.577f)
                horizontalLineToRelative(0.897f)
                verticalLineToRelative(0.895f)
                horizontalLineToRelative(-0.897f)
                close()
                moveToRelative(-0.28f, -3.857f)
                horizontalLineToRelative(1.455f)
                verticalLineToRelative(1.456f)
                horizontalLineTo(4.12f)
                close()
                moveToRelative(-0.224f, -3.801f)
                horizontalLineToRelative(1.904f)
                verticalLineToRelative(1.905f)
                horizontalLineTo(3.895f)
                close()
                moveToRelative(-0.837f, -4.413f)
                horizontalLineTo(20.94f)
                verticalLineToRelative(3.577f)
                horizontalLineToRelative(-7.153f)
                verticalLineToRelative(14.307f)
                horizontalLineToRelative(-3.576f)
                verticalLineTo(6.635f)
                horizontalLineTo(3.058f)
                close()
            }
        }.build()
        return _Thanos!!
    }

@Suppress("ObjectPropertyName")
private var _Thanos: ImageVector? = null
