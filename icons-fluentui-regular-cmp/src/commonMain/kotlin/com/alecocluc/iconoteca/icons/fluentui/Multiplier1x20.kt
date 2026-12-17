package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier1x20: ImageVector
    get() {
        if (_Multiplier1x20 != null) {
            return _Multiplier1x20!!
        }
        _Multiplier1x20 = ImageVector.Builder(
            name = "Multiplier1x20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, -0.3f)
                lineToRelative(-0.22f, 0.3f)
                curveToRelative(-0.33f, 0.48f, -0.7f, 1f, -1.64f, 1.57f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.52f, 0.86f)
                arcTo(6f, 6f, 0f, false, false, 7f, 7.96f)
                verticalLineToRelative(5.54f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(2.85f, 3.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(11.29f, 12f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(12f, 12.71f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(12.71f, 12f)
                lineToRelative(1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(12f, 11.29f)
                lineToRelative(-1.15f, -1.14f)
                close()
            }
        }.build()
        return _Multiplier1x20!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier1x20: ImageVector? = null
