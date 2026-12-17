package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCounterclockwiseInfo48: ImageVector
    get() {
        if (_ArrowCounterclockwiseInfo48 != null) {
            return _ArrowCounterclockwiseInfo48!!
        }
        _ArrowCounterclockwiseInfo48 = ImageVector.Builder(
            name = "ArrowCounterclockwiseInfo48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(42f, 24.04f)
                curveToRelative(-0.8f, -0.5f, -1.65f, -0.93f, -2.55f, -1.26f)
                arcTo(15.5f, 15.5f, 0f, false, false, 12.6f, 13.5f)
                horizontalLineToRelative(4.15f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-6.5f)
                curveTo(9.56f, 16f, 9f, 15.44f, 9f, 14.75f)
                verticalLineToRelative(-6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(2.8f)
                arcTo(18f, 18f, 0f, false, true, 42f, 24f)
                verticalLineToRelative(0.04f)
                close()
                moveTo(24f, 42f)
                horizontalLineToRelative(0.04f)
                curveToRelative(-0.5f, -0.8f, -0.93f, -1.65f, -1.26f, -2.55f)
                arcToRelative(15.5f, 15.5f, 0f, false, true, -14.07f, -18f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.47f, -0.4f)
                arcTo(18f, 18f, 0f, false, false, 24f, 42f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(11f, 11f, 0f, true, true, 22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, -22f, 0f)
                close()
                moveToRelative(10f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(1f, -13.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
            }
        }.build()
        return _ArrowCounterclockwiseInfo48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwiseInfo48: ImageVector? = null
