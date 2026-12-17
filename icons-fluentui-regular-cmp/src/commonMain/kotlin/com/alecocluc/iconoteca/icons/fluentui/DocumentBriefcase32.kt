package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentBriefcase32: ImageVector
    get() {
        if (_DocumentBriefcase32 != null) {
            return _DocumentBriefcase32!!
        }
        _DocumentBriefcase32 = ImageVector.Builder(
            name = "DocumentBriefcase32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(10.17f)
                arcToRelative(3f, 3f, 0f, false, true, 2.12f, 0.88f)
                lineToRelative(5.83f, 5.83f)
                arcToRelative(3f, 3f, 0f, false, true, 0.88f, 2.12f)
                verticalLineTo(27f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-5.71f)
                curveToRelative(0.13f, -0.4f, 0.21f, -0.81f, 0.21f, -1.25f)
                verticalLineTo(28f)
                horizontalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(12f)
                horizontalLineToRelative(-5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(9.54f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2f, 1.01f)
                verticalLineTo(5f)
                close()
                moveToRelative(15f, 5f)
                horizontalLineToRelative(4.59f)
                lineTo(19f, 4.41f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                close()
                moveTo(5.5f, 18f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(4.25f)
                curveToRelative(-1.16f, 0f, -2.11f, 0.88f, -2.24f, 2f)
                horizontalLineTo(2f)
                verticalLineToRelative(7.25f)
                curveTo(2f, 29.99f, 3f, 31f, 4.25f, 31f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(21.5f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -2.24f, -2f)
                horizontalLineTo(13.5f)
                verticalLineTo(18f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(2f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(7f)
                verticalLineTo(18f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _DocumentBriefcase32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentBriefcase32: ImageVector? = null
