package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mention24: ImageVector
    get() {
        if (_Mention24 != null) {
            return _Mention24!!
        }
        _Mention24 = ImageVector.Builder(
            name = "Mention24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                curveToRelative(0f, 3.09f, -1.68f, 5.03f, -3.75f, 5.03f)
                curveToRelative(-1.3f, 0f, -2.44f, -0.76f, -3.11f, -2.09f)
                arcTo(4.34f, 4.34f, 0f, false, true, 11.5f, 17f)
                curveTo(8.93f, 17f, 7f, 14.67f, 7f, 12f)
                reflectiveCurveToRelative(1.93f, -5f, 4.5f, -5f)
                curveToRelative(1.18f, 0f, 2.22f, 0.49f, 3f, 1.27f)
                verticalLineToRelative(-0.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(12f)
                curveToRelative(0f, 2.61f, 1.32f, 3.53f, 2.25f, 3.53f)
                curveToRelative(0.93f, 0f, 2.25f, -0.92f, 2.25f, -3.53f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, -5.6f, 8f)
                curveToRelative(0.29f, -0.11f, 0.63f, -0.05f, 0.85f, 0.17f)
                curveToRelative(0.37f, 0.37f, 0.27f, 1f, -0.22f, 1.19f)
                arcTo(10f, 10f, 0f, true, true, 12f, 2f)
                close()
                moveToRelative(-0.5f, 6.5f)
                curveToRelative(-1.57f, 0f, -3f, 1.48f, -3f, 3.5f)
                reflectiveCurveToRelative(1.43f, 3.5f, 3f, 3.5f)
                reflectiveCurveToRelative(3f, -1.48f, 3f, -3.5f)
                reflectiveCurveToRelative(-1.43f, -3.5f, -3f, -3.5f)
                close()
            }
        }.build()
        return _Mention24!!
    }

@Suppress("ObjectPropertyName")
private var _Mention24: ImageVector? = null
