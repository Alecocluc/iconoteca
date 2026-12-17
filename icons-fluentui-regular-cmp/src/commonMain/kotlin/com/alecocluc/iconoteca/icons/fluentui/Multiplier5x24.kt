package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier5x24: ImageVector
    get() {
        if (_Multiplier5x24 != null) {
            return _Multiplier5x24!!
        }
        _Multiplier5x24 = ImageVector.Builder(
            name = "Multiplier5x24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 7.7f)
                curveToRelative(0.03f, -0.4f, 0.36f, -0.7f, 0.75f, -0.7f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.8f)
                lineToRelative(-0.14f, 2.13f)
                lineToRelative(1.29f, -0.19f)
                arcToRelative(3.42f, 3.42f, 0f, true, true, 0.48f, 6.81f)
                horizontalLineToRelative(-0.36f)
                arcToRelative(3.78f, 3.78f, 0f, false, true, -2.8f, -1.24f)
                lineToRelative(-0.23f, -0.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.12f, -1f)
                lineToRelative(0.23f, 0.25f)
                curveToRelative(0.43f, 0.48f, 1.04f, 0.75f, 1.68f, 0.75f)
                horizontalLineToRelative(0.36f)
                arcToRelative(1.92f, 1.92f, 0f, true, false, -0.27f, -3.82f)
                lineToRelative(-2.2f, 0.31f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.86f, -0.79f)
                lineTo(7f, 7.7f)
                close()
                moveToRelative(7.22f, 4.52f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(1.22f, 1.22f)
                lineToRelative(1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-1.22f, 1.22f)
                lineToRelative(1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-1.22f, -1.22f)
                lineToRelative(-1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(1.22f, -1.22f)
                lineToRelative(-1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(4.75f, 17f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _Multiplier5x24!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier5x24: ImageVector? = null
