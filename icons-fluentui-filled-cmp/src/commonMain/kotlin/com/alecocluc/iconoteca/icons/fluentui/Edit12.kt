package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Edit12: ImageVector
    get() {
        if (_Edit12 != null) {
            return _Edit12!!
        }
        _Edit12 = ImageVector.Builder(
            name = "Edit12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.74f, 1.56f)
                arcToRelative(1.91f, 1.91f, 0f, false, true, 2.7f, 2.7f)
                lineToRelative(-0.23f, 0.24f)
                lineToRelative(-2.7f, -2.7f)
                lineToRelative(0.23f, -0.24f)
                close()
                moveToRelative(-0.95f, 0.94f)
                lineTo(1.65f, 7.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, 0.25f)
                lineToRelative(-0.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.59f, 0.59f)
                lineToRelative(2.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.26f, -0.14f)
                lineTo(9.5f, 5.21f)
                lineTo(6.8f, 2.5f)
                close()
            }
        }.build()
        return _Edit12!!
    }

@Suppress("ObjectPropertyName")
private var _Edit12: ImageVector? = null
