package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CheckmarkStarburst20: ImageVector
    get() {
        if (_CheckmarkStarburst20 != null) {
            return _CheckmarkStarburst20!!
        }
        _CheckmarkStarburst20 = ImageVector.Builder(
            name = "CheckmarkStarburst20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.54f, 1.9f)
                curveToRelative(1.21f, -0.48f, 2.58f, 0.09f, 3.1f, 1.28f)
                lineToRelative(0.43f, 0.98f)
                curveToRelative(0.15f, 0.35f, 0.43f, 0.62f, 0.77f, 0.78f)
                lineToRelative(0.98f, 0.42f)
                arcToRelative(2.42f, 2.42f, 0f, false, true, 1.28f, 3.1f)
                lineToRelative(-0.39f, 1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 1.09f)
                lineToRelative(0.4f, 0.99f)
                arcToRelative(2.42f, 2.42f, 0f, false, true, -1.3f, 3.1f)
                lineToRelative(-0.97f, 0.43f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.77f, 0.77f)
                lineToRelative(-0.43f, 0.98f)
                arcToRelative(2.42f, 2.42f, 0f, false, true, -3.1f, 1.28f)
                lineToRelative(-0.99f, -0.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.1f, 0f)
                lineToRelative(-0.99f, 0.4f)
                arcToRelative(2.42f, 2.42f, 0f, false, true, -3.1f, -1.3f)
                lineToRelative(-0.42f, -0.97f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.78f, -0.77f)
                lineToRelative(-0.98f, -0.43f)
                arcToRelative(2.42f, 2.42f, 0f, false, true, -1.28f, -3.1f)
                lineToRelative(0.39f, -0.99f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -1.1f)
                lineToRelative(-0.4f, -0.99f)
                arcToRelative(2.42f, 2.42f, 0f, false, true, 1.3f, -3.1f)
                lineToRelative(0.97f, -0.42f)
                curveToRelative(0.35f, -0.16f, 0.62f, -0.43f, 0.78f, -0.78f)
                lineToRelative(0.42f, -0.98f)
                arcToRelative(2.42f, 2.42f, 0f, false, true, 3.1f, -1.28f)
                lineToRelative(1f, 0.39f)
                curveToRelative(0.35f, 0.14f, 0.74f, 0.14f, 1.1f, 0f)
                lineToRelative(0.98f, -0.4f)
                close()
                moveToRelative(1.81f, 5.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(9f, 11.29f)
                lineTo(7.35f, 9.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _CheckmarkStarburst20!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkStarburst20: ImageVector? = null
