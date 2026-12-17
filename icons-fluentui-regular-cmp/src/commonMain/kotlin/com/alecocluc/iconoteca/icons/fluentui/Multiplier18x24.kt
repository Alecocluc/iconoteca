package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier18x24: ImageVector
    get() {
        if (_Multiplier18x24 != null) {
            return _Multiplier18x24!!
        }
        _Multiplier18x24 = ImageVector.Builder(
            name = "Multiplier18x24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 9.5f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, -0.86f, 1.93f)
                curveToRelative(0.82f, 0.58f, 1.36f, 1.5f, 1.36f, 2.57f)
                curveToRelative(0f, 1.86f, -1.64f, 3.25f, -3.5f, 3.25f)
                reflectiveCurveTo(9.5f, 15.86f, 9.5f, 14f)
                curveToRelative(0f, -1.07f, 0.54f, -1.99f, 1.36f, -2.57f)
                arcTo(2.6f, 2.6f, 0f, false, true, 10f, 9.5f)
                curveToRelative(0f, -1.6f, 1.43f, -2.75f, 3f, -2.75f)
                reflectiveCurveToRelative(3f, 1.15f, 3f, 2.75f)
                close()
                moveToRelative(-3f, -1.25f)
                curveToRelative(-0.91f, 0f, -1.5f, 0.64f, -1.5f, 1.25f)
                reflectiveCurveToRelative(0.59f, 1.25f, 1.5f, 1.25f)
                reflectiveCurveToRelative(1.5f, -0.64f, 1.5f, -1.25f)
                reflectiveCurveToRelative(-0.59f, -1.25f, -1.5f, -1.25f)
                close()
                moveTo(11f, 14f)
                curveToRelative(0f, 0.9f, 0.83f, 1.75f, 2f, 1.75f)
                reflectiveCurveToRelative(2f, -0.85f, 2f, -1.75f)
                reflectiveCurveToRelative(-0.83f, -1.75f, -2f, -1.75f)
                reflectiveCurveToRelative(-2f, 0.85f, -2f, 1.75f)
                close()
                moveToRelative(7.28f, -1.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(1.22f, 1.22f)
                lineToRelative(-1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(1.22f, -1.22f)
                lineToRelative(1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineToRelative(-1.22f, -1.22f)
                lineToRelative(1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-1.22f, 1.22f)
                lineToRelative(-1.22f, -1.22f)
                close()
                moveTo(8.5f, 16.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(5.45f, 7.03f)
                curveToRelative(0.33f, 0.09f, 0.55f, 0.38f, 0.55f, 0.72f)
                verticalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(9.83f)
                curveToRelative(-0.38f, 0.37f, -0.84f, 0.75f, -1.36f, 1.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.78f, -1.28f)
                arcTo(6.88f, 6.88f, 0f, false, false, 4.6f, 7.37f)
                verticalLineToRelative(-0.01f)
                horizontalLineToRelative(0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.84f, -0.33f)
                close()
            }
        }.build()
        return _Multiplier18x24!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier18x24: ImageVector? = null
