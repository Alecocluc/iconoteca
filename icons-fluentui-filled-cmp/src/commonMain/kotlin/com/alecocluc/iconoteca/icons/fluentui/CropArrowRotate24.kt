package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CropArrowRotate24: ImageVector
    get() {
        if (_CropArrowRotate24 != null) {
            return _CropArrowRotate24!!
        }
        _CropArrowRotate24 = ImageVector.Builder(
            name = "CropArrowRotate24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.33f, 7.56f)
                arcTo(8.01f, 8.01f, 0f, false, true, 17.3f, 6f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(0.85f)
                arcToRelative(10.01f, 10.01f, 0f, false, false, -15.33f, 1.6f)
                arcToRelative(1f, 1f, 0f, true, false, 1.66f, 1.1f)
                close()
                moveTo(5f, 19.16f)
                verticalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-0.3f)
                arcToRelative(8.01f, 8.01f, 0f, false, false, 11.97f, -1.56f)
                arcToRelative(1f, 1f, 0f, false, true, 1.66f, 1.12f)
                arcTo(10.02f, 10.02f, 0f, false, true, 5f, 19.16f)
                close()
                moveTo(10f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(7f)
                close()
                moveToRelative(4f, 3.88f)
                verticalLineTo(13f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.12f)
                curveTo(16f, 9.3f, 14.71f, 8f, 13.12f, 8f)
                horizontalLineTo(11f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.12f)
                curveToRelative(0.49f, 0f, 0.88f, 0.4f, 0.88f, 0.88f)
                close()
            }
        }.build()
        return _CropArrowRotate24!!
    }

@Suppress("ObjectPropertyName")
private var _CropArrowRotate24: ImageVector? = null
