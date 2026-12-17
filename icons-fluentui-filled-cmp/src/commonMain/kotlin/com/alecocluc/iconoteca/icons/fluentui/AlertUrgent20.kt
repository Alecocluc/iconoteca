package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlertUrgent20: ImageVector
    get() {
        if (_AlertUrgent20 != null) {
            return _AlertUrgent20!!
        }
        _AlertUrgent20 = ImageVector.Builder(
            name = "AlertUrgent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.47f, 12.25f)
                arcToRelative(5.16f, 5.16f, 0f, false, true, 9.42f, -4.2f)
                lineToRelative(1.22f, 2.75f)
                lineToRelative(1.67f, 1.62f)
                curveToRelative(0.38f, 0.37f, 0.27f, 1f, -0.22f, 1.22f)
                lineToRelative(-9.73f, 4.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.05f, -0.65f)
                lineTo(3.68f, 15f)
                lineToRelative(-1.21f, -2.75f)
                close()
                moveToRelative(6.36f, 5.09f)
                arcToRelative(1.49f, 1.49f, 0f, false, false, 2.68f, -1.2f)
                lineToRelative(-2.68f, 1.2f)
                close()
                moveToRelative(3.26f, -12.61f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.69f, -0.14f)
                arcToRelative(6.17f, 6.17f, 0f, false, true, 2.91f, 4.91f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                curveToRelative(0f, -0.13f, 0f, -0.26f, -0.02f, -0.39f)
                arcToRelative(5.17f, 5.17f, 0f, false, false, -2.45f, -3.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.13f, -0.7f)
                close()
                moveToRelative(0.49f, -2.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.68f, -0.16f)
                curveToRelative(2.46f, 1.5f, 4.58f, 3.8f, 4.74f, 7.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.04f)
                curveToRelative(-0.14f, -3.68f, -2f, -5.7f, -4.26f, -7.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.16f, -0.69f)
                close()
            }
        }.build()
        return _AlertUrgent20!!
    }

@Suppress("ObjectPropertyName")
private var _AlertUrgent20: ImageVector? = null
