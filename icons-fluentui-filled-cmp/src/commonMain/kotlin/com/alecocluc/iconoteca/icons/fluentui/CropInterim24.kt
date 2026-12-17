package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CropInterim24: ImageVector
    get() {
        if (_CropInterim24 != null) {
            return _CropInterim24!!
        }
        _CropInterim24 = ImageVector.Builder(
            name = "CropInterim24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.67f, 9.1f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -5.17f, 11.52f)
                verticalLineToRelative(0.63f)
                curveToRelative(0f, 0.38f, -0.29f, 0.7f, -0.65f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.65f)
                verticalLineToRelative(-2.6f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.64f, -0.74f)
                horizontalLineToRelative(2.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.48f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineToRelative(-0.74f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, 8f, -4f)
                arcToRelative(5f, 5f, 0f, false, false, -3.6f, -4.8f)
                lineToRelative(-0.24f, -1.6f)
                close()
                moveTo(14.5f, 3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.97f, 4.8f)
                lineToRelative(0.82f, 5.32f)
                arcTo(2.5f, 2.5f, 0f, true, true, 13.5f, 17f)
                horizontalLineTo(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -2.78f, -3.88f)
                lineToRelative(0.82f, -5.3f)
                arcTo(2.5f, 2.5f, 0f, true, true, 7.5f, 4f)
                horizontalLineToRelative(4.99f)
                curveToRelative(0.46f, -0.6f, 1.18f, -1f, 2f, -1f)
                close()
                moveToRelative(-2.5f, 2.5f)
                horizontalLineTo(8f)
                curveToRelative(0f, 1.2f, -0.84f, 2.2f, -1.96f, 2.45f)
                lineToRelative(-0.8f, 5.16f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 15.31f)
                lineToRelative(0.01f, 0.19f)
                horizontalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.76f, -2.39f)
                lineToRelative(-0.8f, -5.16f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 5.67f)
                verticalLineTo(5.5f)
                close()
            }
        }.build()
        return _CropInterim24!!
    }

@Suppress("ObjectPropertyName")
private var _CropInterim24: ImageVector? = null
