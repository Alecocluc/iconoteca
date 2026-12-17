package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeadphonesConvertible16: ImageVector
    get() {
        if (_HeadphonesConvertible16 != null) {
            return _HeadphonesConvertible16!!
        }
        _HeadphonesConvertible16 = ImageVector.Builder(
            name = "HeadphonesConvertible16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.14f, 4.17f)
                arcToRelative(0.47f, 0.47f, 0f, false, true, 0.74f, -0.06f)
                curveToRelative(0.17f, 0.18f, 0.2f, 0.46f, 0.06f, 0.67f)
                curveTo(2.34f, 5.7f, 2f, 6.8f, 2f, 8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 12.5f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.41f, 0.42f, -2.73f, 1.14f, -3.83f)
                close()
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, 7f)
                verticalLineToRelative(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(14f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, false, -9.22f, -5.06f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.67f, -0.06f)
                arcToRelative(0.47f, 0.47f, 0f, false, true, 0.06f, -0.74f)
                arcTo(6.96f, 6.96f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(-6f, 9f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(-4f)
                horizontalLineTo(2f)
                close()
                moveToRelative(9f, 4f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _HeadphonesConvertible16!!
    }

@Suppress("ObjectPropertyName")
private var _HeadphonesConvertible16: ImageVector? = null
