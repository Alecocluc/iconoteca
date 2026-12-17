package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BreakoutRoom24: ImageVector
    get() {
        if (_BreakoutRoom24 != null) {
            return _BreakoutRoom24!!
        }
        _BreakoutRoom24 = ImageVector.Builder(
            name = "BreakoutRoom24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-5.04f)
                curveToRelative(0.8f, -0.85f, 1.29f, -2f, 1.29f, -3.25f)
                verticalLineToRelative(-3f)
                arcTo(4.75f, 4.75f, 0f, false, false, 9.25f, 10f)
                horizontalLineToRelative(-3f)
                curveToRelative(-1.26f, 0f, -2.4f, 0.49f, -3.25f, 1.29f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(0f, 8.5f)
                verticalLineToRelative(3f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(3f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 14.75f)
                close()
            }
        }.build()
        return _BreakoutRoom24!!
    }

@Suppress("ObjectPropertyName")
private var _BreakoutRoom24: ImageVector? = null
