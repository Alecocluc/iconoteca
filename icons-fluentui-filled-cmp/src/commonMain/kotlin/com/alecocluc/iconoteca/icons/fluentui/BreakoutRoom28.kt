package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BreakoutRoom28: ImageVector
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
                horizontalLineToRelative(-6.83f)
                arcTo(5.23f, 5.23f, 0f, false, false, 16f, 21.25f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -2.9f, -2.35f, -5.25f, -5.25f, -5.25f)
                horizontalLineToRelative(-4f)
                curveToRelative(-1.47f, 0f, -2.8f, 0.6f, -3.75f, 1.58f)
                verticalLineTo(6.75f)
                close()
                moveToRelative(0f, 10.5f)
                verticalLineToRelative(4f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineToRelative(4f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineToRelative(-4f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-4f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 17.25f)
                close()
            }
        }.build()
        return _BreakoutRoom28!!
    }

@Suppress("ObjectPropertyName")
private var _BreakoutRoom28: ImageVector? = null
