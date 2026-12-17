package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookOpen48: ImageVector
    get() {
        if (_BookOpen48 != null) {
            return _BookOpen48!!
        }
        _BookOpen48 = ImageVector.Builder(
            name = "BookOpen48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 8f)
                curveToRelative(1.6f, 0f, 3.04f, 0.72f, 4f, 1.85f)
                arcTo(5.24f, 5.24f, 0f, false, true, 28f, 8f)
                horizontalLineToRelative(13.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 44f, 10.75f)
                verticalLineToRelative(26.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 41.25f, 40f)
                horizontalLineTo(28f)
                curveToRelative(-1.6f, 0f, -3.04f, -0.72f, -4f, -1.85f)
                arcTo(5.24f, 5.24f, 0f, false, true, 20f, 40f)
                horizontalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4f, 37.25f)
                verticalLineToRelative(-26.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6.75f, 8f)
                horizontalLineTo(20f)
                close()
                moveToRelative(2.75f, 26.75f)
                verticalLineToRelative(-21.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 20f, 10.5f)
                horizontalLineTo(6.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(26.5f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineTo(20f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, -2.75f)
                close()
                moveToRelative(2.5f, -21.5f)
                verticalLineToRelative(21.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 28f, 37.5f)
                horizontalLineToRelative(13.25f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineToRelative(-26.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineTo(28f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, 2.75f)
                close()
            }
        }.build()
        return _BookOpen48!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen48: ImageVector? = null
