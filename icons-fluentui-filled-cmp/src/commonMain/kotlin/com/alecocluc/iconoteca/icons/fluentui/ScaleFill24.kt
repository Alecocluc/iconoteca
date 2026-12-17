package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ScaleFill24: ImageVector
    get() {
        if (_ScaleFill24 != null) {
            return _ScaleFill24!!
        }
        _ScaleFill24 = ImageVector.Builder(
            name = "ScaleFill24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 3f)
                curveTo(4.01f, 3f, 3f, 4f, 3f, 5.25f)
                verticalLineToRelative(13.5f)
                curveTo(3f, 19.99f, 4f, 21f, 5.25f, 21f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(5.25f)
                curveTo(21f, 4.01f, 20f, 3f, 18.75f, 3f)
                horizontalLineTo(5.25f)
                close()
                moveTo(6f, 6.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.69f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(7.5f, 8.56f)
                verticalLineToRelative(0.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineTo(6.74f)
                close()
                moveToRelative(11.78f, 11.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.53f, 0.22f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.69f)
                lineToRelative(-1.72f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(1.72f, 1.72f)
                verticalLineToRelative(-0.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.2f, -0.08f, 0.4f, -0.22f, 0.53f)
                close()
                moveTo(18f, 6.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.69f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(1.72f, -1.72f)
                horizontalLineToRelative(-0.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, 0.75f)
                close()
                moveTo(6.22f, 17.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.22f, -0.53f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(0.69f)
                lineToRelative(1.72f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineTo(8.56f, 16.5f)
                horizontalLineToRelative(0.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineTo(6.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.53f, -0.22f)
                close()
            }
        }.build()
        return _ScaleFill24!!
    }

@Suppress("ObjectPropertyName")
private var _ScaleFill24: ImageVector? = null
