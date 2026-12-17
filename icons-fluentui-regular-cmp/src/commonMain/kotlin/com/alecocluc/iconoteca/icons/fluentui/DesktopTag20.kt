package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopTag20: ImageVector
    get() {
        if (_DesktopTag20 != null) {
            return _DesktopTag20!!
        }
        _DesktopTag20 = ImageVector.Builder(
            name = "DesktopTag20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.38f, 11f)
                curveToRelative(0.4f, 0f, 0.8f, 0.16f, 1.08f, 0.45f)
                lineToRelative(3.1f, 3.14f)
                curveToRelative(0.6f, 0.6f, 0.58f, 1.57f, -0.02f, 2.15f)
                lineToRelative(-2.95f, 2.84f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -0.03f)
                lineToRelative(-3.04f, -3.1f)
                arcToRelative(1.51f, 1.51f, 0f, false, true, -0.43f, -1.06f)
                verticalLineToRelative(-2.88f)
                curveToRelative(0f, -0.83f, 0.68f, -1.51f, 1.51f, -1.51f)
                horizontalLineToRelative(2.87f)
                close()
                moveTo(16f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(7.59f)
                lineToRelative(-0.83f, -0.85f)
                lineToRelative(-0.17f, -0.15f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.59f)
                lineToRelative(0.13f, 0.15f)
                lineToRelative(0.83f, 0.85f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(-2.25f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
            }
        }.build()
        return _DesktopTag20!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopTag20: ImageVector? = null
