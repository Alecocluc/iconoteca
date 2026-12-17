package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DismissCircle20: ImageVector
    get() {
        if (_DismissCircle20 != null) {
            return _DismissCircle20!!
        }
        _DismissCircle20 = ImageVector.Builder(
            name = "DismissCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveTo(7.8f, 7.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.63f, 0.06f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, 0.64f)
                lineTo(9.3f, 10f)
                lineToRelative(-2.12f, 2.12f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, 0.64f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.2f, 0.13f, 0.47f, 0.11f, 0.64f, -0.06f)
                lineTo(10f, 10.7f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.2f, 0.13f, 0.46f, 0.11f, 0.64f, -0.06f)
                lineToRelative(0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.06f, -0.64f)
                lineTo(10.7f, 10f)
                lineToRelative(2.12f, -2.12f)
                lineToRelative(0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.06f, -0.64f)
                lineToRelative(-0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, 0.06f)
                lineTo(10f, 9.3f)
                lineTo(7.88f, 7.17f)
                lineToRelative(-0.07f, -0.06f)
                close()
            }
        }.build()
        return _DismissCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _DismissCircle20: ImageVector? = null
