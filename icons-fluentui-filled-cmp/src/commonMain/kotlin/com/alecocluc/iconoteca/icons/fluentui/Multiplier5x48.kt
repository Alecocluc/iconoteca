package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Multiplier5x48: ImageVector
    get() {
        if (_Multiplier5x48 != null) {
            return _Multiplier5x48!!
        }
        _Multiplier5x48 = ImageVector.Builder(
            name = "Multiplier5x48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.52f, 15.29f)
                arcTo(1.5f, 1.5f, 0f, false, true, 16f, 14f)
                horizontalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-7.7f)
                lineToRelative(-0.55f, 3.83f)
                lineToRelative(3.13f, -0.28f)
                arcToRelative(6.99f, 6.99f, 0f, true, true, 0.63f, 13.95f)
                horizontalLineToRelative(-0.56f)
                curveToRelative(-2.15f, 0f, -4.19f, -0.9f, -5.62f, -2.5f)
                lineToRelative(-0.44f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.22f, -2f)
                lineToRelative(0.45f, 0.5f)
                curveToRelative(0.86f, 0.95f, 2.1f, 1.5f, 3.39f, 1.5f)
                horizontalLineToRelative(0.56f)
                arcToRelative(3.99f, 3.99f, 0f, true, false, -0.36f, -7.96f)
                lineToRelative(-5.01f, 0.45f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.62f, -1.7f)
                lineToRelative(1f, -7f)
                close()
                moveToRelative(14.92f, 9.15f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineTo(34f, 26.88f)
                lineToRelative(2.44f, -2.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 2.12f)
                lineTo(36.12f, 29f)
                lineToRelative(2.44f, 2.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 2.12f)
                lineTo(34f, 31.12f)
                lineToRelative(-2.44f, 2.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                lineTo(31.88f, 29f)
                lineToRelative(-2.44f, -2.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                close()
                moveTo(10.25f, 34f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _Multiplier5x48!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier5x48: ImageVector? = null
