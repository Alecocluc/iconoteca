package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoPerson16: ImageVector
    get() {
        if (_VideoPerson16 != null) {
            return _VideoPerson16!!
        }
        _VideoPerson16 = ImageVector.Builder(
            name = "VideoPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 9f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveTo(1f, 4.75f)
                curveTo(1f, 3.78f, 1.78f, 3f, 2.75f, 3f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(2.75f)
                curveTo(1.78f, 13f, 1f, 12.22f, 1f, 11.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(6f, 12f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(5f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _VideoPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPerson16: ImageVector? = null
