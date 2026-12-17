package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoPerson24: ImageVector
    get() {
        if (_VideoPerson24 != null) {
            return _VideoPerson24!!
        }
        _VideoPerson24 = ImageVector.Builder(
            name = "VideoPerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.75f, 4f)
                curveTo(20.99f, 4f, 22f, 5f, 22f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(22f, 19f, 20.99f, 20f, 19.75f, 20f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 20f, 2f, 19f, 2f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(2f, 5.01f, 3f, 4f, 4.25f, 4f)
                horizontalLineToRelative(15.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.42f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2.75f)
                curveToRelative(0f, -0.92f, 0.7f, -1.67f, 1.6f, -1.74f)
                lineToRelative(0.15f, -0.01f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.91f, 0f, 1.67f, 0.7f, 1.74f, 1.6f)
                verticalLineToRelative(2.9f)
                horizontalLineToRelative(2.76f)
                curveToRelative(0.41f, 0f, 0.75f, -0.33f, 0.75f, -0.75f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(-4.5f, 10f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.24f, 0.2f)
                lineToRelative(-0.01f, 0.05f)
                verticalLineToRelative(2.75f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-2.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.2f, -0.24f)
                lineToRelative(-0.06f, -0.01f)
                close()
                moveTo(12f, 7f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _VideoPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPerson24: ImageVector? = null
