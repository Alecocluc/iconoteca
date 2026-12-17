package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CropArrowRotate24: ImageVector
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
                moveTo(4.7f, 7.64f)
                arcTo(8.5f, 8.5f, 0f, false, true, 18.48f, 6.5f)
                horizontalLineToRelative(-1.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.64f)
                arcTo(9.98f, 9.98f, 0f, false, false, 3.42f, 6.86f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.28f, 0.78f)
                close()
                moveToRelative(-0.2f, 10.98f)
                verticalLineToRelative(1.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(5.52f)
                arcToRelative(8.48f, 8.48f, 0f, false, false, 13.78f, -1.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.28f, 0.78f)
                arcTo(10f, 10f, 0f, false, true, 4.5f, 18.62f)
                close()
                moveToRelative(5f, -11.87f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(8f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(3.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 10.75f, 16f)
                horizontalLineToRelative(3.75f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(16f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(5f, 4f)
                verticalLineToRelative(2.75f)
                horizontalLineTo(16f)
                verticalLineToRelative(-2.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 13.25f, 8f)
                horizontalLineTo(10.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(2.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                close()
            }
        }.build()
        return _CropArrowRotate24!!
    }

@Suppress("ObjectPropertyName")
private var _CropArrowRotate24: ImageVector? = null
