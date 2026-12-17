package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Trophy32: ImageVector
    get() {
        if (_Trophy32 != null) {
            return _Trophy32!!
        }
        _Trophy32 = ImageVector.Builder(
            name = "Trophy32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 7.5f)
                verticalLineToRelative(4f)
                arcTo(4.5f, 4.5f, 0f, false, false, 8.25f, 16f)
                arcTo(8f, 8f, 0f, false, false, 15f, 21.93f)
                verticalLineTo(24f)
                horizontalLineToRelative(-3.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8f, 27.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(13f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, -3.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(-2.06f)
                arcToRelative(8f, 8f, 0f, false, false, 6.75f, -5.95f)
                arcTo(4.5f, 4.5f, 0f, false, false, 28f, 11.5f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 5f)
                horizontalLineTo(24f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(11f)
                close()
                moveToRelative(13f, 5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, 2.45f)
                verticalLineTo(7f)
                close()
                moveTo(8f, 13.95f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -2.45f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(6.95f)
                close()
                moveTo(10f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(9f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(5f)
                close()
                moveToRelative(0f, 22.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(-0.5f)
                close()
            }
        }.build()
        return _Trophy32!!
    }

@Suppress("ObjectPropertyName")
private var _Trophy32: ImageVector? = null
