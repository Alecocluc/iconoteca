package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CropArrowRotate20: ImageVector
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
                moveTo(10f, 3f)
                arcToRelative(7f, 7f, 0f, false, false, -6.13f, 3.62f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.31f, -0.73f)
                arcTo(8.5f, 8.5f, 0f, false, true, 16.5f, 4.52f)
                verticalLineTo(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.11f)
                arcTo(6.98f, 6.98f, 0f, false, false, 10f, 3f)
                close()
                moveTo(3.5f, 16.75f)
                verticalLineToRelative(-1.27f)
                arcToRelative(8.48f, 8.48f, 0f, false, false, 13.94f, -1.37f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.3f, -0.73f)
                arcToRelative(7f, 7f, 0f, false, true, -11.5f, 1.12f)
                horizontalLineToRelative(1.11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveTo(7f, 7f)
                horizontalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.25f)
                curveTo(7f, 11.99f, 8f, 13f, 9.25f, 13f)
                horizontalLineToRelative(2.25f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(13f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(7f)
                close()
                moveToRelative(4.5f, 3.5f)
                verticalLineTo(9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(9.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.25f)
                curveTo(11.99f, 7f, 13f, 8f, 13f, 9.25f)
                verticalLineToRelative(1.25f)
                horizontalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _CropArrowRotate20!!
    }

@Suppress("ObjectPropertyName")
private var _CropArrowRotate20: ImageVector? = null
