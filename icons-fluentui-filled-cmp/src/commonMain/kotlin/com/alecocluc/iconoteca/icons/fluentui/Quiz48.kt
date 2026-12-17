package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Quiz48: ImageVector
    get() {
        if (_Quiz48 != null) {
            return _Quiz48!!
        }
        _Quiz48 = ImageVector.Builder(
            name = "Quiz48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35.75f, 6f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                close()
                moveToRelative(-23.5f, 28f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(24.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineToRelative(-24.5f)
                close()
                moveToRelative(0f, -6f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                horizontalLineToRelative(24.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineToRelative(-24.5f)
                close()
                moveToRelative(7.25f, -17f)
                curveToRelative(-0.5f, 0f, -0.96f, 0.3f, -1.16f, 0.77f)
                lineToRelative(-4.75f, 11.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.32f, 0.96f)
                lineToRelative(0.7f, -1.71f)
                horizontalLineToRelative(5.78f)
                lineToRelative(0.7f, 1.71f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.32f, -0.95f)
                lineToRelative(-4.76f, -11.5f)
                curveTo(20.46f, 11.3f, 20f, 11f, 19.5f, 11f)
                close()
                moveToRelative(12.25f, 0f)
                curveToRelative(-0.7f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineTo(15f)
                horizontalLineToRelative(-2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(2.75f)
                verticalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                verticalLineTo(17.5f)
                horizontalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineTo(33f)
                verticalLineToRelative(-2.75f)
                curveToRelative(0f, -0.7f, -0.56f, -1.25f, -1.25f, -1.25f)
                close()
                moveToRelative(-10.4f, 9.02f)
                horizontalLineToRelative(-3.7f)
                lineToRelative(1.85f, -4.5f)
                lineToRelative(1.85f, 4.5f)
                close()
            }
        }.build()
        return _Quiz48!!
    }

@Suppress("ObjectPropertyName")
private var _Quiz48: ImageVector? = null
