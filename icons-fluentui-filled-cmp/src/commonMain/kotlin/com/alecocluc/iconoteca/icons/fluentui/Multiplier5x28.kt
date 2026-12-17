package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Multiplier5x28: ImageVector
    get() {
        if (_Multiplier5x28 != null) {
            return _Multiplier5x28!!
        }
        _Multiplier5x28 = ImageVector.Builder(
            name = "Multiplier5x28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.88f)
                lineTo(8f, 13.13f)
                arcToRelative(1f, 1f, 0f, false, false, 1.12f, 1.11f)
                lineToRelative(2.57f, -0.3f)
                arcToRelative(2.3f, 2.3f, 0f, true, true, 0.27f, 4.56f)
                horizontalLineToRelative(-0.15f)
                curveToRelative(-0.7f, 0f, -1.37f, -0.3f, -1.84f, -0.83f)
                lineToRelative(-0.72f, -0.83f)
                arcToRelative(1f, 1f, 0f, true, false, -1.5f, 1.32f)
                lineToRelative(0.72f, 0.82f)
                arcToRelative(4.44f, 4.44f, 0f, false, false, 3.34f, 1.52f)
                horizontalLineToRelative(0.15f)
                arcToRelative(4.3f, 4.3f, 0f, true, false, -0.51f, -8.55f)
                lineToRelative(-1.3f, 0.16f)
                lineToRelative(0.24f, -2.11f)
                horizontalLineToRelative(4.11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(7.8f, 6.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(1.3f, 1.29f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.42f)
                lineTo(21.42f, 17f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineTo(20f, 18.42f)
                lineToRelative(-1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineTo(18.58f, 17f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
                moveTo(6.5f, 19.24f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _Multiplier5x28!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier5x28: ImageVector? = null
