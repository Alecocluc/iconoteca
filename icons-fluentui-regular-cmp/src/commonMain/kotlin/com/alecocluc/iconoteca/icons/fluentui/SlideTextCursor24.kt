package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideTextCursor24: ImageVector
    get() {
        if (_SlideTextCursor24 != null) {
            return _SlideTextCursor24!!
        }
        _SlideTextCursor24 = ImageVector.Builder(
            name = "SlideTextCursor24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveTo(6f, 11.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.42f)
                curveToRelative(-0.1f, 0.23f, -0.17f, 0.48f, -0.17f, 0.75f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(14.5f, -5f)
                verticalLineToRelative(7.65f)
                lineToRelative(1.5f, 1.66f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 19.25f, 4f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 20f)
                horizontalLineTo(14f)
                verticalLineToRelative(-1.5f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                close()
                moveTo(6.75f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(8.74f, -2.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.82f, 0.2f)
                lineToRelative(6.37f, 7.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, 1.23f)
                lineToRelative(-3.54f, -0.88f)
                lineToRelative(-2.03f, 3.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.37f, -0.42f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.31f, 0.2f, -0.59f, 0.49f, -0.7f)
                close()
            }
        }.build()
        return _SlideTextCursor24!!
    }

@Suppress("ObjectPropertyName")
private var _SlideTextCursor24: ImageVector? = null
