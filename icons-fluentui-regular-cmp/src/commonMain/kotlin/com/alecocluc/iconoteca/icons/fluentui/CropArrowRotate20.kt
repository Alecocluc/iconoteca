package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CropArrowRotate20: ImageVector
    get() {
        if (_CropArrowRotate20 != null) {
            return _CropArrowRotate20!!
        }
        _CropArrowRotate20 = ImageVector.Builder(
            name = "CropArrowRotate20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.8f, 6.73f)
                arcTo(7f, 7f, 0f, false, true, 15.75f, 6f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1.84f)
                arcToRelative(7.99f, 7.99f, 0f, false, false, -13.58f, 0.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.89f, 0.46f)
                close()
                moveTo(6f, 14f)
                horizontalLineTo(4.25f)
                arcToRelative(7f, 7f, 0f, false, false, 11.94f, -0.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.89f, 0.46f)
                arcToRelative(8f, 8f, 0f, false, true, -13.58f, 0.94f)
                verticalLineToRelative(1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveToRelative(1.5f, -9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(13f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(13f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(7f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(4.5f, 6f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(9f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _CropArrowRotate20!!
    }

@Suppress("ObjectPropertyName")
private var _CropArrowRotate20: ImageVector? = null
