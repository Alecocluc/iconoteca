package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Edit24: ImageVector
    get() {
        if (_Edit24 != null) {
            return _Edit24!!
        }
        _Edit24 = ImageVector.Builder(
            name = "Edit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.9f, 3.05f)
                arcToRelative(3.58f, 3.58f, 0f, true, true, 5.05f, 5.06f)
                lineToRelative(-0.89f, 0.9f)
                lineTo(15f, 3.93f)
                lineToRelative(0.9f, -0.9f)
                close()
                moveTo(13.93f, 5f)
                lineToRelative(-10f, 10f)
                curveToRelative(-0.4f, 0.4f, -0.7f, 0.92f, -0.82f, 1.48f)
                lineToRelative(-1.1f, 4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.9f, 0.9f)
                lineToRelative(4.6f, -1.1f)
                arcTo(3.1f, 3.1f, 0f, false, false, 9f, 20.07f)
                lineToRelative(10f, -10f)
                lineTo(13.94f, 5f)
                close()
            }
        }.build()
        return _Edit24!!
    }

@Suppress("ObjectPropertyName")
private var _Edit24: ImageVector? = null
