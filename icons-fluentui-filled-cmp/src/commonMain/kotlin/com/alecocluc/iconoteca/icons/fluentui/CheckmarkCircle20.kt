package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CheckmarkCircle20: ImageVector
    get() {
        if (_CheckmarkCircle20 != null) {
            return _CheckmarkCircle20!!
        }
        _CheckmarkCircle20 = ImageVector.Builder(
            name = "CheckmarkCircle20",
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
                moveToRelative(3.36f, 5.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, -0.06f)
                lineToRelative(-0.07f, 0.06f)
                lineTo(9f, 11.3f)
                lineTo(7.35f, 9.65f)
                lineToRelative(-0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.07f, 0.07f)
                lineToRelative(2f, 2f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.17f, 0.11f, 0.4f, 0.11f, 0.56f, 0f)
                lineToRelative(0.07f, -0.06f)
                lineToRelative(4f, -4f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.06f, -0.63f)
                close()
            }
        }.build()
        return _CheckmarkCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkCircle20: ImageVector? = null
