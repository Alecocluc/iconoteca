package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Ribbon12: ImageVector
    get() {
        if (_Ribbon12 != null) {
            return _Ribbon12!!
        }
        _Ribbon12 = ImageVector.Builder(
            name = "Ribbon12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 8f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, 7f)
                close()
                moveToRelative(0f, 1f)
                curveToRelative(0.73f, 0f, 1.41f, -0.2f, 2f, -0.54f)
                verticalLineToRelative(2.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.78f, 0.42f)
                lineTo(6f, 10.1f)
                lineToRelative(-1.22f, 0.82f)
                arcTo(0.5f, 0.5f, 0f, false, true, 4f, 10.5f)
                verticalLineTo(8.46f)
                curveToRelative(0.59f, 0.35f, 1.27f, 0.54f, 2f, 0.54f)
                close()
            }
        }.build()
        return _Ribbon12!!
    }

@Suppress("ObjectPropertyName")
private var _Ribbon12: ImageVector? = null
