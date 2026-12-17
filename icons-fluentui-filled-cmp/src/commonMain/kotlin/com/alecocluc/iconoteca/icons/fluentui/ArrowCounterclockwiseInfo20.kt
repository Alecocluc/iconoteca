package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCounterclockwiseInfo20: ImageVector
    get() {
        if (_ArrowCounterclockwiseInfo20 != null) {
            return _ArrowCounterclockwiseInfo20!!
        }
        _ArrowCounterclockwiseInfo20 = ImageVector.Builder(
            name = "ArrowCounterclockwiseInfo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 9.89f)
                curveToRelative(-0.47f, -0.3f, -1f, -0.55f, -1.55f, -0.7f)
                arcTo(6f, 6f, 0f, false, false, 6.03f, 5.5f)
                horizontalLineToRelative(1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.16f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 12.5f, 5.48f)
                close()
                moveTo(2.5f, 10f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 7.39f, 7.5f)
                curveToRelative(-0.3f, -0.47f, -0.55f, -1f, -0.7f, -1.55f)
                arcTo(6f, 6f, 0f, false, true, 4f, 9.78f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, -0.06f)
                verticalLineTo(10f)
                close()
                moveToRelative(7.5f, 4.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(4.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(0f, -5.13f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.24f)
                close()
            }
        }.build()
        return _ArrowCounterclockwiseInfo20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwiseInfo20: ImageVector? = null
