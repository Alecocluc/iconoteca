package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopMac24: ImageVector
    get() {
        if (_DesktopMac24 != null) {
            return _DesktopMac24!!
        }
        _DesktopMac24 = ImageVector.Builder(
            name = "DesktopMac24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 3f)
                curveTo(3.01f, 3f, 2f, 4f, 2f, 5.25f)
                verticalLineToRelative(10.5f)
                curveTo(2f, 16.99f, 3f, 18f, 4.25f, 18f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(18f)
                horizontalLineToRelative(5.25f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(5.25f)
                curveTo(22f, 4.01f, 21f, 3f, 19.75f, 3f)
                horizontalLineTo(4.25f)
                close()
                moveTo(13f, 18f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.45f, 0.1f, 0.88f, 0.3f, 1.25f)
                horizontalLineToRelative(-2.6f)
                curveToRelative(0.2f, -0.38f, 0.3f, -0.8f, 0.3f, -1.25f)
                verticalLineTo(18f)
                horizontalLineToRelative(2f)
                close()
                moveTo(3.5f, 5.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(13f)
                horizontalLineToRelative(-17f)
                verticalLineTo(5.25f)
                close()
                moveToRelative(0f, 9.25f)
                horizontalLineToRelative(17f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(14.5f)
                close()
            }
        }.build()
        return _DesktopMac24!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopMac24: ImageVector? = null
