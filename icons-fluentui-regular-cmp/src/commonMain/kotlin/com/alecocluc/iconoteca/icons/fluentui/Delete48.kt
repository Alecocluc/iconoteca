package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Delete48: ImageVector
    get() {
        if (_Delete48 != null) {
            return _Delete48!!
        }
        _Delete48 = ImageVector.Builder(
            name = "Delete48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 10.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-0.5f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                close()
                moveToRelative(-2.5f, 0.5f)
                verticalLineToRelative(-0.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 13f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(11.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-2.92f)
                lineToRelative(-2f, 23.86f)
                arcTo(7.25f, 7.25f, 0f, false, true, 29.61f, 44f)
                horizontalLineTo(18.39f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, -7.22f, -6.64f)
                lineToRelative(-2f, -23.86f)
                horizontalLineTo(6.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineTo(17.5f)
                close()
                moveToRelative(-3.84f, 26.15f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.73f, 4.35f)
                horizontalLineToRelative(11.22f)
                curveToRelative(2.47f, 0f, 4.53f, -1.9f, 4.73f, -4.35f)
                lineToRelative(1.98f, -23.65f)
                horizontalLineTo(11.68f)
                lineToRelative(1.98f, 23.65f)
                close()
                moveToRelative(7.84f, -16.9f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(14.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-14.5f)
                close()
                moveTo(27.75f, 19f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(14.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-14.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _Delete48!!
    }

@Suppress("ObjectPropertyName")
private var _Delete48: ImageVector? = null
