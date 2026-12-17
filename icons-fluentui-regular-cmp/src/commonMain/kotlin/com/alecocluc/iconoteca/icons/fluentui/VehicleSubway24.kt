package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleSubway24: ImageVector
    get() {
        if (_VehicleSubway24 != null) {
            return _VehicleSubway24!!
        }
        _VehicleSubway24 = ImageVector.Builder(
            name = "VehicleSubway24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, true, 20f, 6.75f)
                verticalLineToRelative(9f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -2.89f, 3.65f)
                lineToRelative(2.46f, 1.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.55f, 1.4f)
                lineToRelative(-0.1f, -0.04f)
                lineToRelative(-5.09f, -2.43f)
                horizontalLineToRelative(-3.66f)
                lineToRelative(-5.1f, 2.43f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.64f, -1.36f)
                lineToRelative(2.46f, -1.17f)
                arcTo(3.75f, 3.75f, 0f, false, true, 4f, 15.75f)
                verticalLineToRelative(-9f)
                arcTo(3.75f, 3.75f, 0f, false, true, 7.75f, 3f)
                horizontalLineToRelative(8.5f)
                close()
                moveToRelative(2.25f, 11f)
                horizontalLineToRelative(-13f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(14f)
                close()
                moveTo(8f, 15f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(0.25f, -10.5f)
                horizontalLineToRelative(-8.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(5.75f)
                horizontalLineToRelative(13f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                close()
                moveToRelative(-3f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                close()
            }
        }.build()
        return _VehicleSubway24!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleSubway24: ImageVector? = null
