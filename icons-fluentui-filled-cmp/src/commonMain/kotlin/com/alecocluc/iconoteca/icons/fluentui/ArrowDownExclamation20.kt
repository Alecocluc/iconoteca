package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownExclamation20: ImageVector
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
                moveTo(3f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                curveToRelative(0f, 2.25f, -0.79f, 5.21f, -1.22f, 6.69f)
                curveTo(7.54f, 12.49f, 6.8f, 13f, 6f, 13f)
                reflectiveCurveToRelative(-1.54f, -0.52f, -1.78f, -1.31f)
                curveTo(3.8f, 10.2f, 3f, 7.23f, 3f, 5f)
                close()
                moveToRelative(1f, 11f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveTo(15f, 2.5f)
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
