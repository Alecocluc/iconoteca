package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallMissed20: ImageVector
    get() {
        if (_CallMissed20 != null) {
            return _CallMissed20!!
        }
        _CallMissed20 = ImageVector.Builder(
            name = "CallMissed20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.8f, 7.77f)
                lineToRelative(0.16f, -0.83f)
                curveToRelative(0.16f, -0.82f, -0.15f, -1.7f, -0.8f, -2.28f)
                curveToRelative(-1.57f, -1.38f, -3.84f, -2.16f, -7.17f, -2.16f)
                curveToRelative(-3.32f, 0f, -5.89f, 0.79f, -7.31f, 2.17f)
                curveToRelative(-0.6f, 0.59f, -0.83f, 1.46f, -0.58f, 2.28f)
                lineToRelative(0.25f, 0.83f)
                arcTo(1.74f, 1.74f, 0f, false, false, 4.17f, 9f)
                lineToRelative(1.63f, -0.16f)
                curveToRelative(0.7f, -0.07f, 1f, -0.66f, 1.2f, -1.33f)
                curveToRelative(0.3f, -1f, 0.5f, -1.75f, 0.5f, -1.75f)
                arcToRelative(6.63f, 6.63f, 0f, false, true, 5f, 0f)
                reflectiveCurveToRelative(0.2f, 0.75f, 0.5f, 1.75f)
                curveToRelative(0.22f, 0.74f, 0.75f, 1.26f, 1.47f, 1.33f)
                lineToRelative(1.63f, 0.16f)
                curveToRelative(0.83f, 0.08f, 1.55f, -0.44f, 1.7f, -1.22f)
                close()
                moveTo(9.5f, 11.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(9.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 9f, 14f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-4f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveTo(10f, 10f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _CallMissed20!!
    }

@Suppress("ObjectPropertyName")
private var _CallMissed20: ImageVector? = null
