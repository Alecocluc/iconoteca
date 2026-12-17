package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Agents24: ImageVector
    get() {
        if (_Agents24 != null) {
            return _Agents24!!
        }
        _Agents24 = ImageVector.Builder(
            name = "Agents24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.76f, 4.5f)
                curveToRelative(0.34f, 0f, 0.66f, 0.19f, 0.84f, 0.49f)
                lineToRelative(3.82f, 6.64f)
                curveToRelative(0.13f, 0.23f, 0.13f, 0.51f, 0f, 0.74f)
                lineToRelative(-3.89f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.65f, 0.38f)
                horizontalLineTo(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.38f)
                curveToRelative(0.8f, 0f, 1.55f, -0.43f, 1.95f, -1.13f)
                lineToRelative(3.89f, -6.75f)
                curveToRelative(0.4f, -0.7f, 0.4f, -1.55f, 0f, -2.24f)
                lineTo(17.9f, 4.24f)
                arcToRelative(2.47f, 2.47f, 0f, false, false, -4.5f, 0.48f)
                lineTo(8.91f, 18.84f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, -1.73f, 0.17f)
                lineToRelative(-3.62f, -6.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.01f, -0.73f)
                lineToRelative(3.9f, -6.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.65f, -0.38f)
                horizontalLineToRelative(3.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.12f)
                curveToRelative(-0.8f, 0f, -1.55f, 0.43f, -1.95f, 1.13f)
                lineToRelative(-3.9f, 6.77f)
                curveToRelative(-0.4f, 0.68f, -0.4f, 1.5f, -0.03f, 2.2f)
                lineToRelative(3.62f, 6.62f)
                arcToRelative(2.45f, 2.45f, 0f, false, false, 4.48f, -0.43f)
                lineToRelative(4.5f, -14.12f)
                curveToRelative(0.12f, -0.4f, 0.5f, -0.67f, 0.92f, -0.67f)
                close()
            }
        }.build()
        return _Agents24!!
    }

@Suppress("ObjectPropertyName")
private var _Agents24: ImageVector? = null
