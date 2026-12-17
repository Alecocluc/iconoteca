package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mention16: ImageVector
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
                curveToRelative(0f, 2.13f, -1.1f, 3.5f, -2.5f, 3.5f)
                curveToRelative(-0.89f, 0f, -1.65f, -0.55f, -2.1f, -1.49f)
                arcToRelative(3.17f, 3.17f, 0f, false, true, -2.65f, 1.49f)
                curveTo(5.92f, 11.5f, 4.5f, 9.9f, 4.5f, 8f)
                reflectiveCurveToRelative(1.42f, -3.5f, 3.25f, -3.5f)
                curveToRelative(0.89f, 0f, 1.67f, 0.37f, 2.25f, 0.97f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.87f, 0.9f, 2.5f, 1.5f, 2.5f)
                reflectiveCurveTo(14f, 9.87f, 14f, 8f)
                arcToRelative(6f, 6f, 0f, true, false, -3.75f, 5.56f)
                curveToRelative(0.2f, -0.08f, 0.44f, -0.04f, 0.6f, 0.11f)
                curveToRelative(0.24f, 0.24f, 0.18f, 0.65f, -0.14f, 0.79f)
                arcTo(7f, 7f, 0f, true, true, 8f, 1f)
                close()
                moveToRelative(-0.25f, 4.5f)
                curveTo(6.55f, 5.5f, 5.5f, 6.58f, 5.5f, 8f)
                reflectiveCurveToRelative(1.05f, 2.5f, 2.25f, 2.5f)
                reflectiveCurveTo(10f, 9.42f, 10f, 8f)
                reflectiveCurveTo(8.95f, 5.5f, 7.75f, 5.5f)
                close()
            }
        }.build()
        return _Mention16!!
    }

@Suppress("ObjectPropertyName")
private var _Mention16: ImageVector? = null
