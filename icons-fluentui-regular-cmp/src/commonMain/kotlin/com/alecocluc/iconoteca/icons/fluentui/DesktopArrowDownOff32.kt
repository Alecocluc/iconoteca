package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopArrowDownOff32: ImageVector
    get() {
        if (_DesktopArrowDownOff32 != null) {
            return _DesktopArrowDownOff32!!
        }
        _DesktopArrowDownOff32 = ImageVector.Builder(
            name = "DesktopArrowDownOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 4.17f)
                lineTo(2.3f, 3.7f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, -1.42f)
                lineToRelative(26f, 26f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.42f)
                lineTo(23.6f, 25f)
                horizontalLineTo(20f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 21.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.8f, 0.28f, -1.52f, 0.75f, -2.08f)
                close()
                moveTo(21.6f, 23f)
                lineTo(4.19f, 5.6f)
                curveTo(4.06f, 5.79f, 4f, 6f, 4f, 6.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(16.34f)
                close()
                moveToRelative(6.6f, 1.66f)
                lineTo(26.55f, 23f)
                horizontalLineToRelative(0.21f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(16.3f)
                arcToRelative(9.04f, 9.04f, 0f, false, false, 2f, -1.58f)
                verticalLineToRelative(7.03f)
                curveToRelative(0f, 1.27f, -0.73f, 2.38f, -1.8f, 2.91f)
                close()
                moveTo(6.55f, 3f)
                lineToRelative(2f, 2f)
                horizontalLineToRelative(6.67f)
                arcToRelative(9f, 9f, 0f, false, true, 1.17f, -2f)
                horizontalLineTo(6.54f)
                close()
                moveTo(23.5f, 16f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(1f, -12.25f)
                verticalLineToRelative(7.69f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-4f, 4f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineTo(23f, 11.44f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(18f, 25f)
                horizontalLineToRelative(-3.99f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _DesktopArrowDownOff32!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopArrowDownOff32: ImageVector? = null
