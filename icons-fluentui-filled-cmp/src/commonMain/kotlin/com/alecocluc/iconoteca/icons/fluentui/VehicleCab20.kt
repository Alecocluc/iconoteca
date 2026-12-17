package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleCab20: ImageVector
    get() {
        if (_VehicleCab20 != null) {
            return _VehicleCab20!!
        }
        _VehicleCab20 = ImageVector.Builder(
            name = "VehicleCab20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(3f)
                horizontalLineToRelative(-0.86f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, 2.01f)
                lineToRelative(-0.2f, 0.99f)
                horizontalLineToRelative(-0.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.44f)
                lineToRelative(-0.11f, 0.56f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2f, 9.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(13f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.08f, -1.44f)
                lineToRelative(-0.11f, -0.56f)
                horizontalLineToRelative(0.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                verticalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.65f)
                horizontalLineToRelative(-0.74f)
                lineToRelative(-0.2f, -0.99f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13.86f, 3f)
                horizontalLineTo(13f)
                verticalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(6.14f, 4f)
                horizontalLineToRelative(7.72f)
                curveToRelative(0.72f, 0f, 1.33f, 0.5f, 1.47f, 1.2f)
                lineTo(15.9f, 8f)
                horizontalLineTo(4.11f)
                lineToRelative(0.56f, -2.8f)
                curveTo(4.8f, 4.5f, 5.42f, 4f, 6.14f, 4f)
                close()
                moveTo(5f, 11.5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveTo(6f, 17f)
                verticalLineToRelative(-1f)
                horizontalLineTo(4f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                close()
                moveToRelative(10f, -1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _VehicleCab20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCab20: ImageVector? = null
