package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Backpack20: ImageVector
    get() {
        if (_Backpack20 != null) {
            return _Backpack20!!
        }
        _Backpack20 = ImageVector.Builder(
            name = "Backpack20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.7f, 7f)
                curveTo(7.76f, 7f, 7f, 7.76f, 7f, 8.7f)
                curveToRelative(0f, 0.72f, 0.58f, 1.3f, 1.3f, 1.3f)
                horizontalLineToRelative(3.4f)
                curveToRelative(0.72f, 0f, 1.3f, -0.58f, 1.3f, -1.3f)
                curveToRelative(0f, -0.94f, -0.76f, -1.7f, -1.7f, -1.7f)
                horizontalLineTo(8.7f)
                close()
                moveTo(8f, 8.7f)
                curveToRelative(0f, -0.39f, 0.31f, -0.7f, 0.7f, -0.7f)
                horizontalLineToRelative(2.6f)
                curveToRelative(0.39f, 0f, 0.7f, 0.31f, 0.7f, 0.7f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, -0.3f, 0.3f)
                horizontalLineTo(8.3f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, -0.3f, -0.3f)
                close()
                moveTo(10f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(0.04f)
                arcTo(6f, 6f, 0f, false, false, 4f, 10f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-5f)
                arcToRelative(6f, 6f, 0f, false, false, -3.5f, -5.46f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10f, 2f)
                close()
                moveToRelative(5f, 10f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-8f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(13f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1.5f)
                close()
                moveTo(10f, 4f)
                curveToRelative(-0.5f, 0f, -1f, 0.06f, -1.47f, 0.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.94f, 0f)
                arcTo(6.01f, 6.01f, 0f, false, false, 10f, 4f)
                close()
            }
        }.build()
        return _Backpack20!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack20: ImageVector? = null
