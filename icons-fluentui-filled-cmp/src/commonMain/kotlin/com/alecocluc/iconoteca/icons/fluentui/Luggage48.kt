package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Luggage48: ImageVector
    get() {
        if (_Luggage48 != null) {
            return _Luggage48!!
        }
        _Luggage48 = ImageVector.Builder(
            name = "Luggage48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 3.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(13.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(29.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4.25f)
                curveTo(37.2f, 7f, 40f, 9.8f, 40f, 13.25f)
                verticalLineToRelative(22.5f)
                curveTo(40f, 39.2f, 37.2f, 42f, 33.75f, 42f)
                horizontalLineToRelative(-0.27f)
                lineToRelative(0.02f, 0.25f)
                verticalLineToRelative(1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.09f, 0f, -0.17f, 0.02f, -0.25f)
                horizontalLineTo(16.48f)
                lineToRelative(0.02f, 0.25f)
                verticalLineToRelative(1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.09f, 0f, -0.17f, 0.03f, -0.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 8f, 35.75f)
                verticalLineToRelative(-22.5f)
                curveTo(8f, 9.8f, 10.8f, 7f, 14.25f, 7f)
                horizontalLineTo(18f)
                verticalLineTo(5f)
                horizontalLineToRelative(-0.75f)
                curveTo(16.56f, 5f, 16f, 4.44f, 16f, 3.75f)
                close()
                moveTo(20.5f, 5f)
                verticalLineToRelative(2f)
                horizontalLineTo(27f)
                verticalLineTo(5f)
                horizontalLineToRelative(-6.5f)
                close()
                moveToRelative(-4.25f, 13f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-15.5f)
                close()
            }
        }.build()
        return _Luggage48!!
    }

@Suppress("ObjectPropertyName")
private var _Luggage48: ImageVector? = null
