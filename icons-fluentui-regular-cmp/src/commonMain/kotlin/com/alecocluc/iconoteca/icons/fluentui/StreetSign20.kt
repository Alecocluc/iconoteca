package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StreetSign20: ImageVector
    get() {
        if (_StreetSign20 != null) {
            return _StreetSign20!!
        }
        _StreetSign20 = ImageVector.Builder(
            name = "StreetSign20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 4f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2.38f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineToRelative(2.06f, 2.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.7f)
                lineToRelative(-2.06f, 2.06f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, 0.59f)
                horizontalLineTo(11f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-6f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                close()
                moveToRelative(1f, 1f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, 6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6f)
                horizontalLineTo(8f)
                close()
                moveTo(4f, 7f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8.38f)
                arcToRelative(1f, 1f, 0f, false, false, 0.7f, -0.3f)
                lineTo(15.8f, 8f)
                lineToRelative(-1.7f, -1.7f)
                arcToRelative(1f, 1f, 0f, false, false, -0.71f, -0.3f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
            }
        }.build()
        return _StreetSign20!!
    }

@Suppress("ObjectPropertyName")
private var _StreetSign20: ImageVector? = null
