package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Multiplier1x24: ImageVector
    get() {
        if (_Multiplier1x24 != null) {
            return _Multiplier1x24!!
        }
        _Multiplier1x24 = ImageVector.Builder(
            name = "Multiplier1x24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 7.9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.85f, -0.52f)
                lineToRelative(-0.08f, 0.12f)
                curveToRelative(-0.4f, 0.67f, -0.84f, 1.4f, -2.08f, 2.14f)
                arcTo(1f, 1f, 0f, false, false, 7f, 11.36f)
                curveToRelative(0.38f, -0.23f, 0.7f, -0.46f, 0.99f, -0.69f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(7.9f)
                close()
                moveToRelative(3.7f, 4.4f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.4f)
                lineToRelative(0.79f, 0.8f)
                lineToRelative(-0.8f, 0.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(0.79f, -0.78f)
                lineToRelative(0.8f, 0.79f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, -1.42f)
                lineToRelative(-0.79f, -0.79f)
                lineToRelative(0.8f, -0.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineToRelative(-0.79f, 0.79f)
                lineToRelative(-0.8f, -0.8f)
                close()
            }
        }.build()
        return _Multiplier1x24!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier1x24: ImageVector? = null
