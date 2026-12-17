package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalligraphyPenCheckmark20: ImageVector
    get() {
        if (_CalligraphyPenCheckmark20 != null) {
            return _CalligraphyPenCheckmark20!!
        }
        _CalligraphyPenCheckmark20 = ImageVector.Builder(
            name = "CalligraphyPenCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(13.5f, 6.29f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.5f, 11f)
                lineToRelative(0.33f, -0.01f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.2f, 0.42f)
                lineToRelative(-3.46f, 5.91f)
                curveToRelative(-0.15f, 0.27f, -0.4f, 0.47f, -0.67f, 0.58f)
                verticalLineToRelative(-7.03f)
                arcToRelative(1f, 1f, 0f, false, false, 0.46f, -1.16f)
                curveToRelative(0.95f, 0.8f, 2.19f, 1.29f, 3.54f, 1.29f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 5.5f)
                curveToRelative(0f, 1.35f, 0.49f, 2.59f, 1.3f, 3.54f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, 1.83f)
                verticalLineToRelative(7.04f)
                arcToRelative(1.37f, 1.37f, 0f, false, true, -0.7f, -0.59f)
                lineToRelative(-3.46f, -5.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.1f, -2.34f)
                lineTo(6.7f, 6f)
                horizontalLineToRelative(-0.2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 4.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.52f)
                lineTo(9f, 5.5f)
                close()
            }
        }.build()
        return _CalligraphyPenCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _CalligraphyPenCheckmark20: ImageVector? = null
