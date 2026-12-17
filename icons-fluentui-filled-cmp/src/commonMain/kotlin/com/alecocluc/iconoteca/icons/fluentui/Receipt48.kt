package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Receipt48: ImageVector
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
                moveTo(10.25f, 6f)
                arcTo(4.25f, 4.25f, 0f, false, false, 6f, 10.25f)
                verticalLineToRelative(25.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 42f, 42f, 39.2f, 42f, 35.75f)
                verticalLineTo(28f)
                horizontalLineToRelative(-8f)
                verticalLineTo(10.25f)
                curveTo(34f, 7.9f, 32.1f, 6f, 29.75f, 6f)
                horizontalLineToRelative(-19.5f)
                close()
                moveTo(34f, 30.5f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(5.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineTo(34f)
                verticalLineToRelative(-9f)
                close()
                moveTo(13f, 15.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(11.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-11.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(14.25f, 23f)
                horizontalLineToRelative(11.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-11.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                close()
                moveTo(13f, 33.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-5.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
            }
        }.build()
        return _Receipt48!!
    }

@Suppress("ObjectPropertyName")
private var _Receipt48: ImageVector? = null
