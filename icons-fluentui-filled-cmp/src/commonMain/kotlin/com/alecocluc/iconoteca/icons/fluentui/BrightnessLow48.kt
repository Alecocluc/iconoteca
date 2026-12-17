package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BrightnessLow48: ImageVector
    get() {
        if (_BrightnessLow48 != null) {
            return _BrightnessLow48!!
        }
        _BrightnessLow48 = ImageVector.Builder(
            name = "BrightnessLow48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.25f, 8.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                verticalLineToRelative(-2.5f)
                close()
                moveToRelative(8.77f, 15.8f)
                arcToRelative(9.98f, 9.98f, 0f, true, true, -19.95f, 0f)
                arcToRelative(9.98f, 9.98f, 0f, false, true, 19.95f, 0f)
                close()
                moveToRelative(-2.5f, 0f)
                arcToRelative(7.48f, 7.48f, 0f, false, false, -7.47f, -7.48f)
                horizontalLineTo(24f)
                verticalLineToRelative(14.95f)
                horizontalLineToRelative(0.05f)
                arcToRelative(7.48f, 7.48f, 0f, false, false, 7.47f, -7.47f)
                close()
                moveTo(41f, 24f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.7f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                close()
                moveTo(25.25f, 37.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                verticalLineToRelative(-2.5f)
                close()
                moveTo(12f, 24f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.7f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                close()
                moveToRelative(2.13f, -11.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineToRelative(-1.5f, -1.5f)
                close()
                moveToRelative(-1.76f, 23.26f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, -1.76f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.76f)
                close()
                moveToRelative(21.5f, -23.26f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(1.5f, -1.5f)
                close()
                moveToRelative(1.76f, 23.26f)
                curveToRelative(-0.48f, 0.5f, -1.28f, 0.5f, -1.76f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.76f, -1.76f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                close()
            }
        }.build()
        return _BrightnessLow48!!
    }

@Suppress("ObjectPropertyName")
private var _BrightnessLow48: ImageVector? = null
