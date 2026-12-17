package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleCab16: ImageVector
    get() {
        if (_VehicleCab16 != null) {
            return _VehicleCab16!!
        }
        _VehicleCab16 = ImageVector.Builder(
            name = "VehicleCab16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 9.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(11.5f, 9f)
                arcTo(0.75f, 0.75f, 0f, true, true, 10f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(-5f, -8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(-0.68f)
                arcToRelative(2f, 2f, 0f, false, false, -1.98f, 1.74f)
                lineTo(3.17f, 5f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.54f)
                verticalLineToRelative(0.07f)
                curveTo(2.43f, 6.27f, 2f, 6.83f, 2f, 7.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(12f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.04f, -1.43f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.68f)
                lineToRelative(-0.16f, -1.25f)
                arcTo(2f, 2f, 0f, false, false, 10.68f, 2f)
                horizontalLineTo(10f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(4.05f, 6f)
                lineToRelative(0.28f, -2.13f)
                arcTo(1f, 1f, 0f, false, true, 5.32f, 3f)
                horizontalLineToRelative(5.36f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.87f)
                lineTo(11.93f, 6f)
                horizontalLineTo(4.05f)
                close()
                moveTo(13f, 10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _VehicleCab16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCab16: ImageVector? = null
