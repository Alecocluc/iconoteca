package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BreakoutRoom28: ImageVector
    get() {
        if (_BreakoutRoom28 != null) {
            return _BreakoutRoom28!!
        }
        _BreakoutRoom28 = ImageVector.Builder(
            name = "BreakoutRoom28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineToRelative(-5.33f)
                curveToRelative(0.44f, -0.43f, 0.8f, -0.94f, 1.07f, -1.5f)
                horizontalLineToRelative(4.26f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(4.26f)
                curveToRelative(-0.56f, 0.26f, -1.07f, 0.63f, -1.5f, 1.07f)
                verticalLineTo(6.75f)
                close()
                moveTo(15.25f, 23.5f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, -3f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineToRelative(-5.5f)
                arcTo(3.74f, 3.74f, 0f, false, true, 6.75f, 12f)
                horizontalLineToRelative(5.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 16f, 15.75f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.84f, -0.28f, 1.62f, -0.75f, 2.25f)
                close()
                moveTo(4.5f, 15.75f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(5.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-5.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                close()
            }
        }.build()
        return _BreakoutRoom28!!
    }

@Suppress("ObjectPropertyName")
private var _BreakoutRoom28: ImageVector? = null
