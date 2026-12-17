package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Washer48: ImageVector
    get() {
        if (_Washer48 != null) {
            return _Washer48!!
        }
        _Washer48 = ImageVector.Builder(
            name = "Washer48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 16f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, 0f, 21f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, 0f, -21f)
                close()
                moveToRelative(-8f, 10.5f)
                arcToRelative(8f, 8f, 0f, false, true, 15.9f, -1.32f)
                lineToRelative(-0.03f, 0.03f)
                curveToRelative(-0.46f, 0.5f, -0.94f, 1f, -1.82f, 1.39f)
                curveToRelative(-1.07f, 0.46f, -2.82f, 0.73f, -5.85f, -0.03f)
                curveToRelative(-3.38f, -0.84f, -5.66f, -0.34f, -7.25f, 0.65f)
                curveToRelative(-0.31f, 0.2f, -0.59f, 0.4f, -0.84f, 0.61f)
                arcTo(8.05f, 8.05f, 0f, false, true, 16f, 26.5f)
                close()
                moveToRelative(2f, -14.25f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(25.25f, 11f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(-13f, -5f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 42f, 42f, 39.2f, 42f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveTo(8.5f, 12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-23.5f)
                close()
            }
        }.build()
        return _Washer48!!
    }

@Suppress("ObjectPropertyName")
private var _Washer48: ImageVector? = null
