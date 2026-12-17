package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignLeft28: ImageVector
    get() {
        if (_AlignLeft28 != null) {
            return _AlignLeft28!!
        }
        _AlignLeft28 = ImageVector.Builder(
            name = "AlignLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(2.75f)
                close()
                moveTo(8.75f, 5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 6f, 7.75f)
                verticalLineToRelative(2.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8.75f, 13f)
                horizontalLineToRelative(13.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 25f, 10.25f)
                verticalLineToRelative(-2.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22.25f, 5f)
                horizontalLineTo(8.75f)
                close()
                moveTo(7.5f, 7.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(8.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-2.5f)
                close()
                moveTo(8.75f, 15f)
                arcTo(2.75f, 2.75f, 0f, false, false, 6f, 17.75f)
                verticalLineToRelative(2.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8.75f, 23f)
                horizontalLineToRelative(8f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, -2.75f)
                verticalLineToRelative(-2.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 16.75f, 15f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(7.5f, 17.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(8f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-8f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _AlignLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _AlignLeft28: ImageVector? = null
