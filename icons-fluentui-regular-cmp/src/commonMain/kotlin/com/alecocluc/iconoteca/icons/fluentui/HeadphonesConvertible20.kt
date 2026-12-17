package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeadphonesConvertible20: ImageVector
    get() {
        if (_HeadphonesConvertible20 != null) {
            return _HeadphonesConvertible20!!
        }
        _HeadphonesConvertible20 = ImageVector.Builder(
            name = "HeadphonesConvertible20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.35f, 5.56f)
                arcToRelative(0.48f, 0.48f, 0f, false, true, 0.73f, -0.06f)
                curveToRelative(0.18f, 0.18f, 0.2f, 0.46f, 0.06f, 0.67f)
                arcTo(6.97f, 6.97f, 0f, false, false, 3f, 10f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -1.64f, 0.5f, -3.17f, 1.35f, -4.44f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(-1f)
                arcTo(7f, 7f, 0f, false, false, 6.17f, 4.14f)
                arcToRelative(0.53f, 0.53f, 0f, false, true, -0.67f, -0.06f)
                arcToRelative(0.48f, 0.48f, 0f, false, true, 0.06f, -0.73f)
                arcTo(7.96f, 7.96f, 0f, false, true, 10f, 2f)
                close()
                moveTo(3f, 16f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-5f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(11f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _HeadphonesConvertible20!!
    }

@Suppress("ObjectPropertyName")
private var _HeadphonesConvertible20: ImageVector? = null
