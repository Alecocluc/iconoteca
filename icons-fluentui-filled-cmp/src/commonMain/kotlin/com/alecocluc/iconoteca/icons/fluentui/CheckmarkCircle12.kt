package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CheckmarkCircle12: ImageVector
    get() {
        if (_CheckmarkCircle12 != null) {
            return _CheckmarkCircle12!!
        }
        _CheckmarkCircle12 = ImageVector.Builder(
            name = "CheckmarkCircle12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 6f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcTo(5f, 5f, 0f, false, true, 1f, 6f)
                close()
                moveToRelative(7.35f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(5.5f, 6.54f)
                lineTo(4.35f, 5.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2.5f, -2.5f)
                close()
            }
        }.build()
        return _CheckmarkCircle12!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkCircle12: ImageVector? = null
