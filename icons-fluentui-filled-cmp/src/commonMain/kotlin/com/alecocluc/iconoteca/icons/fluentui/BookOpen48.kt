package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookOpen48: ImageVector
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
                curveToRelative(1.58f, 0f, 3f, 0.66f, 4f, 1.73f)
                arcTo(5.48f, 5.48f, 0f, false, true, 28f, 8f)
                horizontalLineToRelative(13f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(26f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(28f)
                curveToRelative(-1.58f, 0f, -3f, -0.66f, -4f, -1.73f)
                arcTo(5.48f, 5.48f, 0f, false, true, 20f, 40f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(13f)
                close()
                moveToRelative(2.5f, 26.5f)
                verticalLineToRelative(-21f)
                arcTo(2.5f, 2.5f, 0f, false, false, 20f, 11f)
                horizontalLineTo(7f)
                verticalLineToRelative(26f)
                horizontalLineToRelative(13f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                close()
                moveToRelative(3f, -21f)
                verticalLineToRelative(21f)
                arcTo(2.5f, 2.5f, 0f, false, false, 28f, 37f)
                horizontalLineToRelative(13f)
                verticalLineTo(11f)
                horizontalLineTo(28f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                close()
            }
        }.build()
        return _BookOpen48!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen48: ImageVector? = null
