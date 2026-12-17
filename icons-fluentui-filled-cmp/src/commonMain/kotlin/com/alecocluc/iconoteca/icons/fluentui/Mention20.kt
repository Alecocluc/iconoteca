package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mention20: ImageVector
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
                curveToRelative(0f, 2.48f, -1.49f, 4f, -3.25f, 4f)
                arcToRelative(3.03f, 3.03f, 0f, false, true, -2.56f, -1.44f)
                arcTo(3.3f, 3.3f, 0f, false, true, 9.5f, 14f)
                curveTo(7.45f, 14f, 6f, 12.09f, 6f, 10f)
                reflectiveCurveToRelative(1.45f, -4f, 3.5f, -4f)
                curveToRelative(0.76f, 0f, 1.45f, 0.27f, 2f, 0.71f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0.04f)
                verticalLineTo(10f)
                curveToRelative(0f, 1.86f, 1.01f, 2.5f, 1.75f, 2.5f)
                reflectiveCurveToRelative(1.75f, -0.64f, 1.75f, -2.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, -4.56f, 6.2f)
                curveToRelative(0.3f, -0.09f, 0.63f, -0.03f, 0.85f, 0.2f)
                curveToRelative(0.38f, 0.37f, 0.27f, 1.01f, -0.23f, 1.18f)
                arcTo(8f, 8f, 0f, true, true, 10f, 2f)
                close()
                moveToRelative(-0.5f, 5.5f)
                curveToRelative(-1f, 0f, -2f, 1f, -2f, 2.5f)
                reflectiveCurveToRelative(1f, 2.5f, 2f, 2.5f)
                reflectiveCurveToRelative(2f, -1f, 2f, -2.5f)
                reflectiveCurveToRelative(-1f, -2.5f, -2f, -2.5f)
                close()
            }
        }.build()
        return _Mention20!!
    }

@Suppress("ObjectPropertyName")
private var _Mention20: ImageVector? = null
