package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Alert12: ImageVector
    get() {
        if (_Alert12 != null) {
            return _Alert12!!
        }
        _Alert12 = ImageVector.Builder(
            name = "Alert12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(1.38f)
                lineToRelative(-0.95f, 1.9f)
                arcTo(0.5f, 0.5f, 0f, false, false, 1.5f, 9f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.72f)
                lineTo(10f, 6.38f)
                verticalLineTo(5f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
                moveToRelative(0f, 10.5f)
                arcTo(2f, 2f, 0f, false, true, 4.06f, 10f)
                horizontalLineToRelative(3.88f)
                arcTo(2f, 2f, 0f, false, true, 6f, 11.5f)
                close()
            }
        }.build()
        return _Alert12!!
    }

@Suppress("ObjectPropertyName")
private var _Alert12: ImageVector? = null
