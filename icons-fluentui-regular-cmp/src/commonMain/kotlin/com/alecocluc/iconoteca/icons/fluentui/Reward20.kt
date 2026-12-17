package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Reward20: ImageVector
    get() {
        if (_Reward20 != null) {
            return _Reward20!!
        }
        _Reward20 = ImageVector.Builder(
            name = "Reward20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.53f, 3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1.4f)
                curveToRelative(0f, 0.94f, -0.53f, 1.8f, -1.36f, 2.22f)
                lineToRelative(-4.2f, 2.14f)
                arcToRelative(3.54f, 3.54f, 0f, true, true, -2.92f, 0f)
                lineTo(4.36f, 8.12f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.35f, -2.04f)
                verticalLineTo(4.5f)
                curveTo(3f, 3.67f, 3.66f, 3f, 4.5f, 3f)
                horizontalLineToRelative(11.02f)
                close()
                moveTo(10f, 10.95f)
                arcToRelative(2.54f, 2.54f, 0f, true, false, 0f, 5.08f)
                arcToRelative(2.54f, 2.54f, 0f, false, false, 0f, -5.08f)
                close()
                moveTo(12.55f, 4f)
                horizontalLineTo(7.47f)
                verticalLineTo(8.6f)
                lineTo(9.8f, 9.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, 0f)
                lineToRelative(2.31f, -1.18f)
                verticalLineTo(4f)
                close()
                moveTo(6.47f, 4f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1.54f)
                curveToRelative(0.06f, 0.5f, 0.36f, 0.96f, 0.82f, 1.2f)
                lineToRelative(1.65f, 0.84f)
                verticalLineTo(4f)
                close()
                moveToRelative(9.06f, 0f)
                horizontalLineToRelative(-1.98f)
                verticalLineToRelative(4.08f)
                lineToRelative(1.66f, -0.85f)
                curveToRelative(0.5f, -0.25f, 0.82f, -0.77f, 0.82f, -1.33f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _Reward20!!
    }

@Suppress("ObjectPropertyName")
private var _Reward20: ImageVector? = null
