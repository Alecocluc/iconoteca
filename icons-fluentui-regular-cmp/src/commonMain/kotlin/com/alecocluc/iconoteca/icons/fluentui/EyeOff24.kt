package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EyeOff24: ImageVector
    get() {
        if (_EyeOff24 != null) {
            return _EyeOff24!!
        }
        _EyeOff24 = ImageVector.Builder(
            name = "EyeOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.07f, 0.98f)
                lineToRelative(0.07f, 0.08f)
                lineToRelative(4.03f, 4.03f)
                arcToRelative(9.99f, 9.99f, 0f, false, false, -3.95f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.45f, 0.37f)
                arcToRelative(8.49f, 8.49f, 0f, false, true, 3.58f, -5.04f)
                lineToRelative(1.81f, 1.81f)
                arcTo(3.99f, 3.99f, 0f, false, false, 12f, 17f)
                curveToRelative(1.09f, 0f, 2.08f, -0.43f, 2.8f, -1.14f)
                lineToRelative(5.92f, 5.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.13f, -0.98f)
                lineToRelative(-0.07f, -0.08f)
                lineToRelative(-6.11f, -6.11f)
                lineToRelative(-1.2f, -1.2f)
                lineToRelative(-2.87f, -2.87f)
                lineToRelative(-2.88f, -2.88f)
                lineToRelative(-1.13f, -1.13f)
                lineToRelative(-4.31f, -4.31f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                close()
                moveToRelative(7.98f, 9.05f)
                lineToRelative(3.54f, 3.53f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 13f)
                curveToRelative(0f, -0.67f, 0.27f, -1.28f, 0.7f, -1.73f)
                close()
                moveTo(12f, 5.5f)
                arcToRelative(10f, 10f, 0f, false, false, -2.89f, 0.42f)
                lineToRelative(1.24f, 1.24f)
                arcToRelative(8.52f, 8.52f, 0f, false, true, 9.9f, 6.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.45f, -0.36f)
                arcTo(10f, 10f, 0f, false, false, 12f, 5.5f)
                close()
                moveToRelative(0.2f, 3.5f)
                lineToRelative(3.8f, 3.81f)
                arcToRelative(4f, 4f, 0f, false, false, -3.8f, -3.8f)
                close()
            }
        }.build()
        return _EyeOff24!!
    }

@Suppress("ObjectPropertyName")
private var _EyeOff24: ImageVector? = null
