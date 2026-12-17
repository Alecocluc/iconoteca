package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookAdd28: ImageVector
    get() {
        if (_BookAdd28 != null) {
            return _BookAdd28!!
        }
        _BookAdd28 = ImageVector.Builder(
            name = "BookAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 2f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5f, 5.75f)
                verticalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 8.75f, 26f)
                horizontalLineToRelative(6.65f)
                curveToRelative(-0.48f, -0.44f, -0.9f, -0.95f, -1.25f, -1.5f)
                horizontalLineToRelative(-5.4f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.24f, -2f)
                horizontalLineToRelative(6.76f)
                arcTo(7.5f, 7.5f, 0f, false, true, 23f, 13.43f)
                verticalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 19.25f, 2f)
                horizontalLineTo(8.75f)
                close()
                moveTo(8.5f, 6.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-8.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(20f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(20f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(21f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _BookAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _BookAdd28: ImageVector? = null
