package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Important20: ImageVector
    get() {
        if (_Important20 != null) {
            return _Important20!!
        }
        _Important20 = ImageVector.Builder(
            name = "Important20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 2.07f, 0.75f, 4.91f, 1.18f, 6.4f)
                curveToRelative(0.1f, 0.36f, 0.44f, 0.6f, 0.82f, 0.6f)
                curveToRelative(0.39f, 0f, 0.71f, -0.24f, 0.82f, -0.6f)
                curveTo(11.25f, 9.94f, 12f, 7.1f, 12f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveTo(7f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                curveToRelative(0f, 2.25f, -0.79f, 5.21f, -1.22f, 6.69f)
                curveToRelative(-0.24f, 0.8f, -0.97f, 1.31f, -1.78f, 1.31f)
                reflectiveCurveToRelative(-1.54f, -0.52f, -1.78f, -1.31f)
                curveTo(7.8f, 10.2f, 7f, 7.23f, 7f, 5f)
                close()
                moveToRelative(3f, 10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(-2f, 1f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
            }
        }.build()
        return _Important20!!
    }

@Suppress("ObjectPropertyName")
private var _Important20: ImageVector? = null
