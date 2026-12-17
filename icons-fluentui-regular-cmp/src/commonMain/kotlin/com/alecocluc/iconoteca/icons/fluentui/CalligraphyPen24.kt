package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalligraphyPen24: ImageVector
    get() {
        if (_CalligraphyPen24 != null) {
            return _CalligraphyPen24!!
        }
        _CalligraphyPen24 = ImageVector.Builder(
            name = "CalligraphyPen24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.9f, 0.67f, 1.64f, 1.54f, 1.74f)
                lineToRelative(-1.01f, 2.5f)
                curveToRelative(-0.41f, 1f, -0.37f, 2.19f, 0.12f, 3.15f)
                lineToRelative(3.99f, 7.95f)
                curveToRelative(0.28f, 0.56f, 0.8f, 0.91f, 1.36f, 0.91f)
                reflectiveCurveToRelative(1.08f, -0.35f, 1.36f, -0.91f)
                lineToRelative(4f, -7.95f)
                curveToRelative(0.48f, -0.96f, 0.52f, -2.14f, 0.11f, -3.15f)
                lineToRelative(-1.01f, -2.5f)
                curveToRelative(0.87f, -0.1f, 1.54f, -0.84f, 1.54f, -1.74f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(7.34f, 4.75f)
                lineToRelative(1.24f, 3.06f)
                curveToRelative(0.25f, 0.6f, 0.22f, 1.33f, -0.07f, 1.9f)
                lineToRelative(-3.26f, 6.5f)
                verticalLineTo(12.3f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(6.67f)
                lineToRelative(-3.26f, -6.5f)
                arcToRelative(2.37f, 2.37f, 0f, false, true, -0.07f, -1.91f)
                lineTo(9.16f, 7.5f)
                horizontalLineToRelative(5.68f)
                close()
            }
        }.build()
        return _CalligraphyPen24!!
    }

@Suppress("ObjectPropertyName")
private var _CalligraphyPen24: ImageVector? = null
