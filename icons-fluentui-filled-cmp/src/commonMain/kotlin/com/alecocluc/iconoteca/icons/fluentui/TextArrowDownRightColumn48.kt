package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextArrowDownRightColumn48: ImageVector
    get() {
        if (_TextArrowDownRightColumn48 != null) {
            return _TextArrowDownRightColumn48!!
        }
        _TextArrowDownRightColumn48 = ImageVector.Builder(
            name = "TextArrowDownRightColumn48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6.25f)
                curveTo(4f, 5.56f, 4.56f, 5f, 5.25f, 5f)
                horizontalLineToRelative(17.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(5.25f)
                curveTo(4.56f, 7.5f, 4f, 6.94f, 4f, 6.25f)
                close()
                moveToRelative(0f, 7.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(12.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(5.25f)
                curveTo(4.56f, 15f, 4f, 14.44f, 4f, 13.75f)
                close()
                moveToRelative(23f, -1.5f)
                curveTo(27f, 9.9f, 28.9f, 8f, 31.25f, 8f)
                horizontalLineToRelative(6.5f)
                curveTo(40.1f, 8f, 42f, 9.9f, 42f, 12.25f)
                verticalLineTo(19f)
                horizontalLineTo(27f)
                verticalLineToRelative(-6.75f)
                close()
                moveToRelative(0f, 9.25f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-8f)
                horizontalLineTo(27f)
                close()
                moveTo(42f, 32f)
                horizontalLineTo(27f)
                verticalLineToRelative(6.75f)
                curveTo(27f, 41.1f, 28.9f, 43f, 31.25f, 43f)
                horizontalLineToRelative(6.5f)
                curveTo(40.1f, 43f, 42f, 41.1f, 42f, 38.75f)
                verticalLineTo(32f)
                close()
                moveTo(8.5f, 21.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(4.5f)
                curveTo(6f, 29.2f, 8.8f, 32f, 12.25f, 32f)
                horizontalLineToRelative(5.48f)
                lineToRelative(-3.36f, 3.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(5.5f, -5.5f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                lineToRelative(-5.5f, -5.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(3.36f, 3.37f)
                horizontalLineToRelative(-5.48f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _TextArrowDownRightColumn48!!
    }

@Suppress("ObjectPropertyName")
private var _TextArrowDownRightColumn48: ImageVector? = null
