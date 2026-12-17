package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CropArrowRotate16: ImageVector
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
                moveTo(8f, 2.5f)
                curveToRelative(-1.8f, 0f, -3.4f, 0.86f, -4.4f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.2f, -0.9f)
                arcToRelative(7f, 7f, 0f, false, true, 10.1f, -1.16f)
                verticalLineToRelative(-0.89f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.41f)
                curveToRelative(-0.9f, -0.63f, -1.98f, -1f, -3.16f, -1f)
                close()
                moveToRelative(-3.16f, 10f)
                horizontalLineToRelative(0.41f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.89f)
                arcToRelative(6.97f, 6.97f, 0f, false, false, 10.1f, -1.16f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.2f, -0.9f)
                arcToRelative(5.49f, 5.49f, 0f, false, true, -7.56f, 1.2f)
                close()
                moveTo(5.75f, 4f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(7.25f)
                curveTo(6.01f, 11f, 5f, 10f, 5f, 8.75f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(9.5f, 7.25f)
                verticalLineTo(8.5f)
                horizontalLineTo(11f)
                verticalLineTo(7.25f)
                curveTo(11f, 6.01f, 10f, 5f, 8.75f, 5f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
            }
        }.build()
        return _CropArrowRotate16!!
    }

@Suppress("ObjectPropertyName")
private var _CropArrowRotate16: ImageVector? = null
