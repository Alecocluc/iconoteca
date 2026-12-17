package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleCab16: ImageVector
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
                moveTo(6.5f, 1f)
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
                horizontalLineToRelative(9f)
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
                moveToRelative(4.18f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.87f)
                lineTo(11.93f, 6f)
                horizontalLineTo(4.05f)
                lineToRelative(0.28f, -2.13f)
                arcTo(1f, 1f, 0f, false, true, 5.32f, 3f)
                horizontalLineToRelative(5.36f)
                close()
                moveTo(4.5f, 9f)
                arcTo(0.75f, 0.75f, 0f, true, true, 6f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
                moveTo(10f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                arcTo(0.75f, 0.75f, 0f, false, true, 10f, 9f)
                close()
                moveToRelative(1f, 4f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineTo(13f)
                close()
                moveToRelative(-7.5f, 0f)
                horizontalLineTo(5f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(13f)
                close()
            }
        }.build()
        return _VehicleCab16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCab16: ImageVector? = null
