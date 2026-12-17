package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Elevator48: ImageVector
    get() {
        if (_Elevator48 != null) {
            return _Elevator48!!
        }
        _Elevator48 = ImageVector.Builder(
            name = "Elevator48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 8f)
                arcTo(6.25f, 6.25f, 0f, false, false, 4f, 14.25f)
                verticalLineToRelative(19.5f)
                curveTo(4f, 37.2f, 6.8f, 40f, 10.25f, 40f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 40f, 44f, 37.2f, 44f, 33.75f)
                verticalLineToRelative(-19.5f)
                curveTo(44f, 10.8f, 41.2f, 8f, 37.75f, 8f)
                horizontalLineToRelative(-27.5f)
                close()
                moveToRelative(12.5f, 2.5f)
                verticalLineToRelative(27f)
                horizontalLineToRelative(-12.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(12.5f)
                close()
                moveToRelative(2.5f, 27f)
                verticalLineToRelative(-27f)
                horizontalLineToRelative(12.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-12.5f)
                close()
                moveToRelative(13.13f, -11.12f)
                lineToRelative(-4.25f, 4.25f)
                curveToRelative(-0.48f, 0.5f, -1.28f, 0.5f, -1.76f, 0f)
                lineToRelative(-4.25f, -4.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                lineTo(32f, 26.73f)
                verticalLineToRelative(-8.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(8.48f)
                lineToRelative(2.12f, -2.11f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                close()
                moveToRelative(-24.51f, -9.01f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(4.25f, 4.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineTo(16f, 21.27f)
                verticalLineToRelative(8.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-8.48f)
                lineToRelative(-2.12f, 2.11f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(4.25f, -4.25f)
                close()
            }
        }.build()
        return _Elevator48!!
    }

@Suppress("ObjectPropertyName")
private var _Elevator48: ImageVector? = null
