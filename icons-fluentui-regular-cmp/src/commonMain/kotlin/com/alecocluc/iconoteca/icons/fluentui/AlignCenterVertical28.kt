package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignCenterVertical28: ImageVector
    get() {
        if (_AlignCenterVertical28 != null) {
            return _AlignCenterVertical28!!
        }
        _AlignCenterVertical28 = ImageVector.Builder(
            name = "AlignCenterVertical28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.25f, 26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(23f)
                horizontalLineTo(10f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, -2.75f)
                verticalLineToRelative(-2.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 10f, 15f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(7.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, -2.75f)
                verticalLineToRelative(-2.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.25f, 5f)
                horizontalLineToRelative(6.25f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(5.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineToRelative(2.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20.75f, 13f)
                horizontalLineTo(15f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineToRelative(2.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 23f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveTo(18f, 21.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-8f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(4f, -11.25f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(7.25f)
                curveTo(6.56f, 6.5f, 6f, 7.06f, 6f, 7.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _AlignCenterVertical28!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterVertical28: ImageVector? = null
