package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mention16: ImageVector
    get() {
        if (_Mention16 != null) {
            return _Mention16!!
        }
        _Mention16 = ImageVector.Builder(
            name = "Mention16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, 7f)
                lineToRelative(-0.01f, 0.39f)
                curveToRelative(-0.14f, 1.9f, -1.28f, 3.17f, -2.74f, 3.17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.1f, -1.2f)
                arcToRelative(3.11f, 3.11f, 0f, false, true, -2.4f, 1.14f)
                curveTo(5.89f, 11.5f, 4.5f, 9.86f, 4.5f, 8f)
                reflectiveCurveToRelative(1.39f, -3.5f, 3.25f, -3.5f)
                curveToRelative(0.67f, 0f, 1.27f, 0.21f, 1.77f, 0.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.48f, 0.18f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.63f, 0.81f, 2.06f, 1.25f, 2.06f)
                curveToRelative(0.41f, 0f, 1.15f, -0.38f, 1.24f, -1.77f)
                lineTo(13.5f, 8f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -3.68f, 5.19f)
                curveToRelative(0.31f, -0.11f, 0.66f, -0.05f, 0.9f, 0.18f)
                curveToRelative(0.36f, 0.36f, 0.28f, 0.98f, -0.2f, 1.16f)
                arcTo(7f, 7f, 0f, true, true, 8f, 1f)
                close()
                moveToRelative(-0.25f, 5f)
                curveTo(6.85f, 6f, 6f, 6.83f, 6f, 8f)
                reflectiveCurveToRelative(0.85f, 2f, 1.75f, 2f)
                reflectiveCurveTo(9.5f, 9.17f, 9.5f, 8f)
                reflectiveCurveToRelative(-0.85f, -2f, -1.75f, -2f)
                close()
            }
        }.build()
        return _Mention16!!
    }

@Suppress("ObjectPropertyName")
private var _Mention16: ImageVector? = null
