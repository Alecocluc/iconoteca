package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowJoin20: ImageVector
    get() {
        if (_ArrowJoin20 != null) {
            return _ArrowJoin20!!
        }
        _ArrowJoin20 = ImageVector.Builder(
            name = "ArrowJoin20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                curveTo(5f, 6.12f, 7.88f, 9f, 11.5f, 9f)
                horizontalLineToRelative(0.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(12.29f, 10f)
                horizontalLineToRelative(-0.79f)
                arcTo(6.46f, 6.46f, 0f, false, false, 5f, 16.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcToRelative(7.45f, 7.45f, 0f, false, true, 4.78f, -7f)
                arcTo(7.45f, 7.45f, 0f, false, true, 4f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(5.53f, 9.2f)
                arcTo(5.43f, 5.43f, 0f, false, false, 7f, 13.3f)
                verticalLineToRelative(0.7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.7f)
                arcToRelative(5.43f, 5.43f, 0f, false, false, 3.03f, 2.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.53f, -1.36f)
                lineToRelative(2f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-2f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.53f, -1.37f)
                close()
            }
        }.build()
        return _ArrowJoin20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowJoin20: ImageVector? = null
