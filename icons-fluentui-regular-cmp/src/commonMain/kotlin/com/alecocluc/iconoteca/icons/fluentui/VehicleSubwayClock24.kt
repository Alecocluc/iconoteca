package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleSubwayClock24: ImageVector
    get() {
        if (_VehicleSubwayClock24 != null) {
            return _VehicleSubwayClock24!!
        }
        _VehicleSubwayClock24 = ImageVector.Builder(
            name = "VehicleSubwayClock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(6.5f, 3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(0f, 10f)
                curveToRelative(0.89f, 0f, 1.73f, -0.18f, 2.5f, -0.5f)
                horizontalLineToRelative(9.5f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-3.56f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, -0.71f, -1.5f)
                horizontalLineToRelative(4.27f)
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
                verticalLineTo(12.5f)
                curveToRelative(0.77f, 0.32f, 1.61f, 0.5f, 2.5f, 0.5f)
                close()
                moveToRelative(12f, 2.75f)
                verticalLineTo(14f)
                horizontalLineToRelative(-13f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                close()
                moveTo(8f, 15f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _VehicleSubwayClock24!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleSubwayClock24: ImageVector? = null
