package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Gift20: ImageVector
    get() {
        if (_Gift20 != null) {
            return _Gift20!!
        }
        _Gift20 = ImageVector.Builder(
            name = "Gift20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 4f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                verticalLineToRelative(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 15.5f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 4f, -3f)
                curveToRelative(0.46f, -0.6f, 1.18f, -1f, 2f, -1f)
                close()
                moveToRelative(-2.5f, 9f)
                horizontalLineTo(5f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(5.5f, 0f)
                horizontalLineToRelative(-4.5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(11f)
                close()
                moveTo(9.5f, 7f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(7f)
                close()
                moveTo(16f, 7f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(16f)
                verticalLineTo(7f)
                close()
                moveToRelative(-4f, -4f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(6f)
                horizontalLineTo(12f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(8f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.14f, 3f)
                horizontalLineTo(9.5f)
                verticalLineTo(4.36f)
                arcTo(1.5f, 1.5f, 0f, false, false, 8f, 3f)
                close()
            }
        }.build()
        return _Gift20!!
    }

@Suppress("ObjectPropertyName")
private var _Gift20: ImageVector? = null
