package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CropArrowRotate16: ImageVector
    get() {
        if (_CropArrowRotate16 != null) {
            return _CropArrowRotate16!!
        }
        _CropArrowRotate16 = ImageVector.Builder(
            name = "CropArrowRotate16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, false, false, -5.06f, 2.77f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.84f, -0.54f)
                arcTo(7f, 7f, 0f, false, true, 13f, 3.1f)
                verticalLineTo(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.47f)
                curveTo(11.37f, 2.77f, 9.77f, 2f, 8f, 2f)
                close()
                moveTo(3.53f, 12f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1.1f)
                arcToRelative(6.98f, 6.98f, 0f, false, false, 10.9f, -1.13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.84f, -0.54f)
                arcToRelative(6f, 6f, 0f, false, true, -9.53f, 0.77f)
                close()
                moveTo(5.5f, 3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(10f, 7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
            }
        }.build()
        return _CropArrowRotate16!!
    }

@Suppress("ObjectPropertyName")
private var _CropArrowRotate16: ImageVector? = null
