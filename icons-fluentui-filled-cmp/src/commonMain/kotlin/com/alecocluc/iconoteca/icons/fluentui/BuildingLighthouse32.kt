package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingLighthouse32: ImageVector
    get() {
        if (_BuildingLighthouse32 != null) {
            return _BuildingLighthouse32!!
        }
        _BuildingLighthouse32 = ImageVector.Builder(
            name = "BuildingLighthouse32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.76f, 2.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.52f, 0f)
                lineTo(8f, 5.27f)
                curveTo(6.23f, 6.3f, 6.96f, 9f, 9f, 9f)
                verticalLineToRelative(3.11f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -2.37f, 2.73f)
                lineTo(5.02f, 27.47f)
                arcTo(2.25f, 2.25f, 0f, false, false, 7.25f, 30f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.36f, 0f, 2.4f, -1.19f, 2.23f, -2.53f)
                lineToRelative(-1.6f, -12.63f)
                arcTo(3.25f, 3.25f, 0f, false, false, 19f, 12.1f)
                verticalLineTo(9f)
                curveToRelative(2.04f, 0f, 2.77f, -2.7f, 1f, -3.73f)
                lineTo(14.77f, 2.2f)
                close()
                moveTo(7.4f, 24.6f)
                lineToRelative(0.45f, -3.56f)
                lineToRelative(11.9f, -3.17f)
                lineToRelative(0.42f, 3.32f)
                lineToRelative(-12.77f, 3.4f)
                close()
                moveTo(11f, 12f)
                verticalLineTo(9f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(12f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(3.7f, -5.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineToRelative(-2f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 1.4f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(0f, 12f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.4f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                close()
            }
        }.build()
        return _BuildingLighthouse32!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingLighthouse32: ImageVector? = null
