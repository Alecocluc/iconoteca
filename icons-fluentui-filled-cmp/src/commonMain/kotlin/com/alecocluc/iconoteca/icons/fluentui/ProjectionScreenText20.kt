package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ProjectionScreenText20: ImageVector
    get() {
        if (_ProjectionScreenText20 != null) {
            return _ProjectionScreenText20!!
        }
        _ProjectionScreenText20 = ImageVector.Builder(
            name = "ProjectionScreenText20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.5f)
                curveTo(1f, 2.67f, 1.67f, 2f, 2.5f, 2f)
                horizontalLineToRelative(15f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.5f, 2.91f)
                verticalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-4.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(4.91f)
                curveToRelative(-0.58f, -0.2f, -1f, -0.76f, -1f, -1.41f)
                close()
                moveTo(7.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(6f, 9.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveTo(7.5f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _ProjectionScreenText20!!
    }

@Suppress("ObjectPropertyName")
private var _ProjectionScreenText20: ImageVector? = null
