package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCounterclockwiseInfo28: ImageVector
    get() {
        if (_ArrowCounterclockwiseInfo28 != null) {
            return _ArrowCounterclockwiseInfo28!!
        }
        _ArrowCounterclockwiseInfo28 = ImageVector.Builder(
            name = "ArrowCounterclockwiseInfo28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.34f, 7f)
                arcToRelative(9f, 9f, 0f, false, true, 14.64f, 6.42f)
                curveToRelative(0.73f, 0.26f, 1.4f, 0.62f, 2f, 1.07f)
                curveToRelative(0.02f, -0.16f, 0.02f, -0.33f, 0.02f, -0.49f)
                arcTo(11f, 11f, 0f, false, false, 7f, 5.51f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(3.99f)
                arcTo(1f, 1f, 0f, false, false, 6f, 9f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8.34f)
                close()
                moveTo(5f, 14f)
                arcToRelative(9f, 9f, 0f, false, false, 8.42f, 8.98f)
                curveToRelative(0.26f, 0.73f, 0.62f, 1.4f, 1.07f, 2f)
                curveToRelative(-0.16f, 0.02f, -0.33f, 0.02f, -0.49f, 0.02f)
                arcTo(11f, 11f, 0f, false, true, 3.05f, 12.9f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0.2f)
                curveToRelative(-0.03f, 0.3f, -0.05f, 0.6f, -0.05f, 0.9f)
                close()
                moveToRelative(9f, 6.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -13f, 0f)
                close()
                moveToRelative(6.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(0f, -7.13f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.25f)
                close()
            }
        }.build()
        return _ArrowCounterclockwiseInfo28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwiseInfo28: ImageVector? = null
