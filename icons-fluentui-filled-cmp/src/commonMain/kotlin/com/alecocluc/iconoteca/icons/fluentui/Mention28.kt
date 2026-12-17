package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mention28: ImageVector
    get() {
        if (_Mention28 != null) {
            return _Mention28!!
        }
        _Mention28 = ImageVector.Builder(
            name = "Mention28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                curveToRelative(0f, 3.64f, -2f, 5.97f, -4.5f, 5.97f)
                curveToRelative(-1.5f, 0f, -2.83f, -0.85f, -3.64f, -2.31f)
                arcTo(5.3f, 5.3f, 0f, false, true, 13.5f, 20f)
                curveTo(10.37f, 20f, 8f, 17.21f, 8f, 14f)
                reflectiveCurveToRelative(2.37f, -6f, 5.5f, -6f)
                curveToRelative(1.35f, 0f, 2.56f, 0.52f, 3.5f, 1.37f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 3f, 1.5f, 3.97f, 2.5f, 3.97f)
                reflectiveCurveTo(24f, 17f, 24f, 14f)
                arcToRelative(10f, 10f, 0f, true, false, -6.51f, 9.37f)
                curveToRelative(0.4f, -0.15f, 0.86f, -0.07f, 1.17f, 0.24f)
                curveToRelative(0.49f, 0.49f, 0.36f, 1.31f, -0.28f, 1.56f)
                arcTo(12f, 12f, 0f, true, true, 14f, 2f)
                close()
                moveToRelative(-0.5f, 8f)
                curveToRelative(-1.84f, 0f, -3.5f, 1.69f, -3.5f, 4f)
                reflectiveCurveToRelative(1.66f, 4f, 3.5f, 4f)
                reflectiveCurveToRelative(3.5f, -1.69f, 3.5f, -4f)
                reflectiveCurveToRelative(-1.66f, -4f, -3.5f, -4f)
                close()
            }
        }.build()
        return _Mention28!!
    }

@Suppress("ObjectPropertyName")
private var _Mention28: ImageVector? = null
