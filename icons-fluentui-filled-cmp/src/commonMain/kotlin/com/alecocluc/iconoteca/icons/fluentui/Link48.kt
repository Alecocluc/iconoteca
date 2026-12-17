package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Link48: ImageVector
    get() {
        if (_Link48 != null) {
            return _Link48!!
        }
        _Link48 = ImageVector.Builder(
            name = "Link48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(33.25f, 13f)
                curveToRelative(5.84f, 0f, 10.6f, 4.66f, 10.75f, 10.46f)
                verticalLineToRelative(0.79f)
                curveToRelative(0f, 5.84f, -4.66f, 10.6f, -10.46f, 10.75f)
                horizontalLineToRelative(-4.79f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.14f, -3.5f)
                horizontalLineToRelative(4.64f)
                arcToRelative(7.25f, 7.25f, 0f, false, false, 7.25f, -7.01f)
                verticalLineToRelative(-0.74f)
                arcToRelative(7.25f, 7.25f, 0f, false, false, -7.01f, -7.25f)
                horizontalLineToRelative(-4.74f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.14f, -3.5f)
                horizontalLineToRelative(4.64f)
                close()
                moveToRelative(-14f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0.14f, 3.5f)
                horizontalLineToRelative(-4.64f)
                arcToRelative(7.25f, 7.25f, 0f, false, false, -7.25f, 7.01f)
                verticalLineToRelative(0.74f)
                arcToRelative(7.25f, 7.25f, 0f, false, false, 7.01f, 7.25f)
                horizontalLineToRelative(4.74f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0.14f, 3.5f)
                horizontalLineToRelative(-4.64f)
                curveTo(8.91f, 35f, 4.15f, 30.34f, 4f, 24.54f)
                verticalLineToRelative(-0.79f)
                curveTo(4f, 17.91f, 8.66f, 13.15f, 14.46f, 13f)
                horizontalLineToRelative(4.79f)
                close()
                moveTo(14f, 22.25f)
                horizontalLineToRelative(20f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0.14f, 3.5f)
                horizontalLineTo(14f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.14f, -3.5f)
                horizontalLineTo(34f)
                horizontalLineTo(14f)
                close()
            }
        }.build()
        return _Link48!!
    }

@Suppress("ObjectPropertyName")
private var _Link48: ImageVector? = null
