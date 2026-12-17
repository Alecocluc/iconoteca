package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ExpandUpLeft28: ImageVector
    get() {
        if (_ExpandUpLeft28 != null) {
            return _ExpandUpLeft28!!
        }
        _ExpandUpLeft28 = ImageVector.Builder(
            name = "ExpandUpLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.5f, 6.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(14f)
                verticalLineToRelative(-6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 16.75f, 14f)
                horizontalLineToRelative(6.75f)
                verticalLineTo(6.75f)
                close()
                moveToRelative(0f, 8.75f)
                horizontalLineToRelative(-6.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(6.75f)
                horizontalLineToRelative(5.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(15.5f)
                close()
                moveToRelative(-11f, -11.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(5.56f)
                lineToRelative(6.22f, 6.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(5.56f, 4.5f)
                horizontalLineToRelative(6.19f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _ExpandUpLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandUpLeft28: ImageVector? = null
