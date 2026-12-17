package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownExclamation20: ImageVector
    get() {
        if (_ArrowDownExclamation20 != null) {
            return _ArrowDownExclamation20!!
        }
        _ArrowDownExclamation20 = ImageVector.Builder(
            name = "ArrowDownExclamation20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                curveToRelative(0f, 2.09f, -0.75f, 4.93f, -1.18f, 6.4f)
                curveToRelative(-0.1f, 0.36f, -0.43f, 0.6f, -0.82f, 0.6f)
                arcToRelative(0.84f, 0.84f, 0f, false, true, -0.82f, -0.6f)
                curveTo(4.75f, 9.91f, 4f, 7.07f, 4f, 5f)
                close()
                moveToRelative(2f, -3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                curveToRelative(0f, 2.23f, 0.79f, 5.2f, 1.22f, 6.69f)
                curveTo(4.46f, 12.48f, 5.2f, 13f, 6f, 13f)
                reflectiveCurveToRelative(1.54f, -0.52f, 1.78f, -1.31f)
                curveTo(8.2f, 10.2f, 9f, 7.25f, 9f, 5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
                moveTo(5f, 16f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(1f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(9f, -11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(13.8f)
                lineToRelative(-2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(3f, 3f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(15f, 16.29f)
                verticalLineTo(2.5f)
                close()
            }
        }.build()
        return _ArrowDownExclamation20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownExclamation20: ImageVector? = null
