package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Receipt48: ImageVector
    get() {
        if (_Receipt48 != null) {
            return _Receipt48!!
        }
        _Receipt48 = ImageVector.Builder(
            name = "Receipt48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 10.25f)
                curveTo(6f, 7.9f, 7.9f, 6f, 10.25f, 6f)
                horizontalLineToRelative(19.5f)
                curveTo(32.1f, 6f, 34f, 7.9f, 34f, 10.25f)
                verticalLineTo(28f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(7.75f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-25.5f)
                close()
                moveTo(34f, 39.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineTo(30.5f)
                horizontalLineTo(34f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(-2.5f, -29.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-19.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(25.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineTo(31.5f)
                verticalLineTo(10.25f)
                close()
                moveTo(14.25f, 14f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(11.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-11.5f)
                close()
                moveTo(13f, 24.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(11.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-11.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(14.25f, 32f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _Receipt48!!
    }

@Suppress("ObjectPropertyName")
private var _Receipt48: ImageVector? = null
