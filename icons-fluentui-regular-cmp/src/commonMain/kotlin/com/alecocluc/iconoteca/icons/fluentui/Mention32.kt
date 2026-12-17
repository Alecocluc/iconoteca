package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mention32: ImageVector
    get() {
        if (_Mention32 != null) {
            return _Mention32!!
        }
        _Mention32 = ImageVector.Builder(
            name = "Mention32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                verticalLineToRelative(0.01f)
                curveToRelative(0f, 4.26f, -2.2f, 6.99f, -5f, 6.99f)
                curveToRelative(-1.77f, 0f, -3.3f, -1.1f, -4.19f, -2.97f)
                arcTo(6.34f, 6.34f, 0f, false, true, 15.5f, 23f)
                curveTo(11.83f, 23f, 9f, 19.78f, 9f, 16f)
                reflectiveCurveToRelative(2.83f, -7f, 6.5f, -7f)
                curveToRelative(1.77f, 0f, 3.34f, 0.75f, 4.5f, 1.95f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 3.73f, 1.8f, 5f, 3f, 5f)
                reflectiveCurveToRelative(3f, -1.27f, 3f, -5f)
                verticalLineToRelative(-0.02f)
                arcToRelative(12f, 12f, 0f, true, false, -8.45f, 11.48f)
                arcToRelative(1.1f, 1.1f, 0f, false, true, 1.1f, 0.26f)
                curveToRelative(0.51f, 0.51f, 0.35f, 1.38f, -0.34f, 1.6f)
                arcTo(14f, 14f, 0f, true, true, 16f, 2f)
                close()
                moveToRelative(-0.5f, 9f)
                curveToRelative(-2.4f, 0f, -4.5f, 2.15f, -4.5f, 5f)
                reflectiveCurveToRelative(2.1f, 5f, 4.5f, 5f)
                reflectiveCurveToRelative(4.5f, -2.15f, 4.5f, -5f)
                reflectiveCurveToRelative(-2.1f, -5f, -4.5f, -5f)
                close()
            }
        }.build()
        return _Mention32!!
    }

@Suppress("ObjectPropertyName")
private var _Mention32: ImageVector? = null
