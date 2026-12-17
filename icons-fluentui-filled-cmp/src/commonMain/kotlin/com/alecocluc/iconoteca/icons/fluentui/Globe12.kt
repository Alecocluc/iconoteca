package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Globe12: ImageVector
    get() {
        if (_Globe12 != null) {
            return _Globe12!!
        }
        _Globe12 = ImageVector.Builder(
            name = "Globe12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.99f, 6.5f)
                horizontalLineTo(4.01f)
                arcToRelative(8.4f, 8.4f, 0f, false, false, 0.76f, 3.3f)
                curveToRelative(0.5f, 0.97f, 0.99f, 1.2f, 1.23f, 1.2f)
                curveToRelative(0.25f, 0f, 0.74f, -0.23f, 1.23f, -1.2f)
                curveToRelative(0.4f, -0.82f, 0.7f, -1.97f, 0.76f, -3.3f)
                close()
                moveToRelative(-3.98f, -1f)
                arcToRelative(8.4f, 8.4f, 0f, false, true, 0.76f, -3.3f)
                curveTo(5.27f, 1.23f, 5.76f, 1f, 6f, 1f)
                curveToRelative(0.25f, 0f, 0.74f, 0.23f, 1.23f, 1.2f)
                curveToRelative(0.4f, 0.82f, 0.7f, 1.97f, 0.76f, 3.3f)
                horizontalLineTo(4.01f)
                close()
                moveToRelative(-1f, 0f)
                horizontalLineTo(1.03f)
                arcToRelative(5f, 5f, 0f, false, true, 3.06f, -4.12f)
                curveToRelative(-0.6f, 1f, -1.01f, 2.46f, -1.08f, 4.12f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineTo(1.03f)
                arcToRelative(5f, 5f, 0f, false, false, 3.06f, 4.12f)
                curveToRelative(-0.6f, -1f, -1.01f, -2.46f, -1.08f, -4.12f)
                close()
                moveTo(9f, 6.5f)
                horizontalLineToRelative(1.99f)
                arcToRelative(5f, 5f, 0f, false, true, -3.07f, 4.12f)
                curveToRelative(0.6f, -1f, 1.01f, -2.46f, 1.08f, -4.12f)
                close()
                moveToRelative(1.99f, -1f)
                horizontalLineTo(8.99f)
                arcToRelative(8.91f, 8.91f, 0f, false, false, -1.08f, -4.12f)
                arcToRelative(5f, 5f, 0f, false, true, 3.07f, 4.12f)
                close()
            }
        }.build()
        return _Globe12!!
    }

@Suppress("ObjectPropertyName")
private var _Globe12: ImageVector? = null
