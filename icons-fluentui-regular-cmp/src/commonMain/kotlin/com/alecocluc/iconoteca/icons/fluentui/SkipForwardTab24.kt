package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SkipForwardTab24: ImageVector
    get() {
        if (_SkipForwardTab24 != null) {
            return _SkipForwardTab24!!
        }
        _SkipForwardTab24 = ImageVector.Builder(
            name = "SkipForwardTab24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.5f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3.4f)
                arcTo(9.61f, 9.61f, 0f, false, false, 15.47f, 4f)
                arcTo(11.18f, 11.18f, 0f, false, false, 2.6f, 8.89f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.32f, 0.72f)
                arcToRelative(9.69f, 9.69f, 0f, false, true, 11.12f, -4.17f)
                arcToRelative(8.33f, 8.33f, 0f, false, true, 4.13f, 3.06f)
                horizontalLineToRelative(-3.91f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-5.5f)
                close()
                moveTo(8f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(8f)
                close()
                moveToRelative(-2f, 0.5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _SkipForwardTab24!!
    }

@Suppress("ObjectPropertyName")
private var _SkipForwardTab24: ImageVector? = null
