package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mention20: ImageVector
    get() {
        if (_Mention20 != null) {
            return _Mention20!!
        }
        _Mention20 = ImageVector.Builder(
            name = "Mention20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                curveToRelative(0f, 2.5f, -1.38f, 4f, -3f, 4f)
                curveToRelative(-1.07f, 0f, -2.04f, -0.66f, -2.57f, -1.82f)
                arcTo(3.39f, 3.39f, 0f, false, true, 9.5f, 14f)
                curveToRelative(-2f, 0f, -3.5f, -1.87f, -3.5f, -4f)
                reflectiveCurveToRelative(1.5f, -4f, 3.5f, -4f)
                curveToRelative(1f, 0f, 1.88f, 0.47f, 2.5f, 1.2f)
                verticalLineToRelative(-0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(10f)
                lineToRelative(0.01f, 0.39f)
                curveToRelative(0.13f, 1.87f, 1.17f, 2.6f, 1.99f, 2.6f)
                curveToRelative(0.88f, 0f, 2f, -0.83f, 2f, -2.99f)
                arcToRelative(7f, 7f, 0f, true, false, -4.71f, 6.61f)
                curveToRelative(0.2f, -0.06f, 0.41f, -0.02f, 0.56f, 0.13f)
                curveToRelative(0.25f, 0.25f, 0.17f, 0.67f, -0.16f, 0.8f)
                arcTo(8f, 8f, 0f, true, true, 10f, 2f)
                close()
                moveToRelative(-0.5f, 5f)
                curveTo(8.19f, 7f, 7f, 8.27f, 7f, 10f)
                reflectiveCurveToRelative(1.19f, 3f, 2.5f, 3f)
                reflectiveCurveToRelative(2.5f, -1.27f, 2.5f, -3f)
                reflectiveCurveToRelative(-1.19f, -3f, -2.5f, -3f)
                close()
            }
        }.build()
        return _Mention20!!
    }

@Suppress("ObjectPropertyName")
private var _Mention20: ImageVector? = null
