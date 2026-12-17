package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mention24: ImageVector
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
                curveToRelative(0f, 3.06f, -1.8f, 5f, -4f, 5f)
                arcToRelative(3.7f, 3.7f, 0f, false, true, -3.1f, -1.72f)
                curveToRelative(-0.8f, 1.04f, -2f, 1.72f, -3.4f, 1.72f)
                curveTo(8.9f, 17f, 7f, 14.63f, 7f, 12f)
                reflectiveCurveToRelative(1.9f, -5f, 4.5f, -5f)
                curveToRelative(0.95f, 0f, 1.8f, 0.32f, 2.51f, 0.85f)
                arcTo(1f, 1f, 0f, false, true, 16f, 8f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 2.29f, 1.2f, 3f, 2f, 3f)
                reflectiveCurveToRelative(2f, -0.71f, 2f, -3f)
                arcToRelative(8f, 8f, 0f, true, false, -5.42f, 7.57f)
                curveToRelative(0.4f, -0.14f, 0.87f, -0.06f, 1.17f, 0.25f)
                curveToRelative(0.5f, 0.49f, 0.37f, 1.32f, -0.28f, 1.56f)
                arcTo(10f, 10f, 0f, true, true, 12f, 2f)
                close()
                moveToRelative(-0.5f, 7f)
                curveTo(10.24f, 9f, 9f, 10.21f, 9f, 12f)
                reflectiveCurveToRelative(1.24f, 3f, 2.5f, 3f)
                reflectiveCurveToRelative(2.5f, -1.21f, 2.5f, -3f)
                reflectiveCurveToRelative(-1.24f, -3f, -2.5f, -3f)
                close()
            }
        }.build()
        return _Mention24!!
    }

@Suppress("ObjectPropertyName")
private var _Mention24: ImageVector? = null
