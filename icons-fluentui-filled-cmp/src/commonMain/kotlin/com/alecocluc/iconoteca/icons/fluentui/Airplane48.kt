package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Airplane48: ImageVector
    get() {
        if (_Airplane48 != null) {
            return _Airplane48!!
        }
        _Airplane48 = ImageVector.Builder(
            name = "Airplane48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.01f, 3f)
                arcToRelative(2.02f, 2.02f, 0f, false, false, -2f, 2.22f)
                lineToRelative(1.5f, 14.93f)
                lineToRelative(-4.36f, 0.28f)
                lineToRelative(-2.5f, -4.37f)
                arcTo(4.09f, 4.09f, 0f, false, false, 10.1f, 14f)
                arcTo(2.1f, 2.1f, 0f, false, false, 8f, 16.1f)
                verticalLineToRelative(4.84f)
                lineTo(6.96f, 21f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                lineToRelative(1.04f, 0.06f)
                verticalLineToRelative(4.84f)
                curveToRelative(0f, 1.16f, 0.94f, 2.1f, 2.1f, 2.1f)
                curveToRelative(1.47f, 0f, 2.82f, -0.79f, 3.55f, -2.06f)
                lineToRelative(2.5f, -4.37f)
                lineToRelative(4.36f, 0.28f)
                lineToRelative(-1.5f, 14.93f)
                arcTo(2.02f, 2.02f, 0f, false, false, 21f, 45f)
                curveToRelative(1.5f, 0f, 2.85f, -0.87f, 3.47f, -2.23f)
                lineToRelative(6.5f, -14.27f)
                curveToRelative(2.66f, 0.17f, 5.36f, 0.5f, 8.02f, 0.5f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                curveToRelative(-2.66f, 0f, -5.36f, 0.33f, -8.02f, 0.5f)
                lineToRelative(-6.5f, -14.27f)
                arcTo(3.81f, 3.81f, 0f, false, false, 21.01f, 3f)
                close()
            }
        }.build()
        return _Airplane48!!
    }

@Suppress("ObjectPropertyName")
private var _Airplane48: ImageVector? = null
