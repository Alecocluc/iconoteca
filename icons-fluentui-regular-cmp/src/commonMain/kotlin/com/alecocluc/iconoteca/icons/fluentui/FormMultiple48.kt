package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FormMultiple48: ImageVector
    get() {
        if (_FormMultiple48 != null) {
            return _FormMultiple48!!
        }
        _FormMultiple48 = ImageVector.Builder(
            name = "FormMultiple48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 25.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.5f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 15.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(20.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-20.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.25f, 24.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-9.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 5f, 10.75f)
                verticalLineToRelative(21.5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 10.75f, 38f)
                horizontalLineToRelative(21.5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 38f, 32.25f)
                verticalLineToRelative(-21.5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 32.25f, 5f)
                horizontalLineToRelative(-21.5f)
                close()
                moveTo(7.5f, 10.75f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(21.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(21.5f)
                arcToRelative(3.24f, 3.24f, 0f, false, true, -3.25f, 3.25f)
                horizontalLineToRelative(-21.5f)
                arcToRelative(3.24f, 3.24f, 0f, false, true, -3.25f, -3.25f)
                verticalLineToRelative(-21.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.25f, 42.5f)
                curveToRelative(-1.97f, 0f, -3.71f, -1f, -4.75f, -2.5f)
                horizontalLineToRelative(21.75f)
                arcTo(7.75f, 7.75f, 0f, false, false, 40f, 32.25f)
                verticalLineTo(10.5f)
                arcToRelative(5.74f, 5.74f, 0f, false, true, 2.5f, 4.75f)
                verticalLineToRelative(17f)
                curveToRelative(0f, 5.66f, -4.59f, 10.25f, -10.25f, 10.25f)
                horizontalLineToRelative(-17f)
                close()
            }
        }.build()
        return _FormMultiple48!!
    }

@Suppress("ObjectPropertyName")
private var _FormMultiple48: ImageVector? = null
