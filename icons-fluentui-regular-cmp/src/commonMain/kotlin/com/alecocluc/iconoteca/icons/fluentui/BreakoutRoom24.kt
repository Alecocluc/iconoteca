package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BreakoutRoom24: ImageVector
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
                horizontalLineToRelative(-3.54f)
                curveToRelative(0.41f, -0.43f, 0.74f, -0.94f, 0.96f, -1.5f)
                horizontalLineToRelative(2.58f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(2.58f)
                curveToRelative(-0.56f, 0.22f, -1.07f, 0.55f, -1.5f, 0.96f)
                verticalLineTo(6.25f)
                close()
                moveTo(13.49f, 19.5f)
                curveToRelative(-0.58f, 0.9f, -1.59f, 1.5f, -2.74f, 1.5f)
                horizontalLineToRelative(-4.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineToRelative(-4.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6.25f, 10f)
                horizontalLineToRelative(4.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.64f, -0.19f, 1.24f, -0.51f, 1.75f)
                close()
                moveTo(4.5f, 13.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                close()
            }
        }.build()
        return _BreakoutRoom24!!
    }

@Suppress("ObjectPropertyName")
private var _BreakoutRoom24: ImageVector? = null
