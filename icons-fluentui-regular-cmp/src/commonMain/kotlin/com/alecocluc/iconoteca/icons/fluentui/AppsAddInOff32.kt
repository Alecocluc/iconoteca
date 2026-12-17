package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AppsAddInOff32: ImageVector
    get() {
        if (_AppsAddInOff32 != null) {
            return _AppsAddInOff32!!
        }
        _AppsAddInOff32 = ImageVector.Builder(
            name = "AppsAddInOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(27.23f, 28.64f)
                lineToRelative(1.06f, 1.07f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, 1.42f)
                lineToRelative(1.07f, 1.06f)
                curveToRelative(-0.23f, 0.44f, -0.36f, 0.95f, -0.36f, 1.48f)
                verticalLineToRelative(19.5f)
                curveTo(3f, 27.55f, 4.46f, 29f, 6.25f, 29f)
                horizontalLineToRelative(19.5f)
                curveToRelative(0.53f, 0f, 1.04f, -0.13f, 1.48f, -0.36f)
                close()
                moveTo(25.59f, 27f)
                horizontalLineTo(17f)
                verticalLineToRelative(-8.59f)
                lineTo(25.59f, 27f)
                close()
                moveToRelative(-12f, -12f)
                horizontalLineTo(5f)
                verticalLineTo(6.41f)
                lineTo(13.59f, 15f)
                close()
                moveTo(15f, 6.25f)
                verticalLineToRelative(5.21f)
                lineToRelative(2f, 2f)
                verticalLineTo(6.25f)
                curveTo(17f, 4.45f, 15.54f, 3f, 13.75f, 3f)
                horizontalLineTo(6.54f)
                lineToRelative(2f, 2f)
                horizontalLineToRelative(5.21f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                close()
                moveTo(20.54f, 17f)
                lineToRelative(-2f, -2f)
                horizontalLineToRelative(7.21f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(7.21f)
                lineToRelative(-2f, -2f)
                verticalLineToRelative(-5.21f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-5.21f)
                close()
                moveTo(25f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineTo(23f)
                verticalLineToRelative(3.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(25f)
                verticalLineTo(3.5f)
                close()
                moveTo(5f, 17f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(10f)
                horizontalLineTo(6.25f)
                curveTo(5.56f, 27f, 5f, 26.44f, 5f, 25.75f)
                verticalLineTo(17f)
                close()
            }
        }.build()
        return _AppsAddInOff32!!
    }

@Suppress("ObjectPropertyName")
private var _AppsAddInOff32: ImageVector? = null
