package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Multiplier5x24: ImageVector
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
                moveTo(7.01f, 7.86f)
                arcTo(1f, 1f, 0f, false, true, 8f, 7f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(8.87f)
                lineToRelative(-0.19f, 1.3f)
                lineToRelative(0.35f, -0.05f)
                arcToRelative(3.65f, 3.65f, 0f, true, true, 0.55f, 7.25f)
                arcToRelative(3.7f, 3.7f, 0f, false, true, -2.73f, -1.2f)
                lineToRelative(-0.34f, -0.38f)
                arcToRelative(1f, 1f, 0f, true, true, 1.48f, -1.34f)
                lineToRelative(0.34f, 0.37f)
                curveToRelative(0.31f, 0.35f, 0.77f, 0.55f, 1.25f, 0.55f)
                arcToRelative(1.65f, 1.65f, 0f, true, false, -0.24f, -3.28f)
                lineToRelative(-1.68f, 0.27f)
                arcToRelative(1f, 1f, 0f, false, true, -1.15f, -1.13f)
                lineToRelative(0.5f, -3.5f)
                close()
                moveToRelative(7.28f, 4.43f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(0.79f, 0.8f)
                lineToRelative(0.8f, -0.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.42f)
                lineToRelative(-0.79f, 0.79f)
                lineToRelative(0.8f, 0.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-0.79f, -0.79f)
                lineToRelative(-0.8f, 0.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(0.79f, -0.79f)
                lineToRelative(-0.8f, -0.8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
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
