package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Luggage48: ImageVector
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
                moveTo(15f, 19.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-15.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(17.25f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineTo(18f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3.75f)
                arcTo(6.25f, 6.25f, 0f, false, false, 8f, 13.25f)
                verticalLineToRelative(22.5f)
                arcTo(6.25f, 6.25f, 0f, false, false, 14.03f, 42f)
                curveToRelative(-0.02f, 0.08f, -0.03f, 0.16f, -0.03f, 0.25f)
                verticalLineToRelative(1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.09f, 0f, -0.17f, -0.02f, -0.25f)
                horizontalLineToRelative(14.54f)
                lineToRelative(-0.02f, 0.25f)
                verticalLineToRelative(1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.09f, 0f, -0.17f, -0.02f, -0.25f)
                horizontalLineToRelative(0.27f)
                curveTo(37.2f, 42f, 40f, 39.2f, 40f, 35.75f)
                verticalLineToRelative(-22.5f)
                curveTo(40f, 9.8f, 37.2f, 7f, 33.75f, 7f)
                horizontalLineTo(29.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-13.5f)
                close()
                moveTo(27f, 5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-6.5f)
                verticalLineTo(5f)
                horizontalLineTo(27f)
                close()
                moveTo(14.25f, 9.5f)
                horizontalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(22.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-22.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                close()
            }
        }.build()
        return _Luggage48!!
    }

@Suppress("ObjectPropertyName")
private var _Luggage48: ImageVector? = null
