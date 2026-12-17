package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Code20: ImageVector
    get() {
        if (_Code20 != null) {
            return _Code20!!
        }
        _Code20 = ImageVector.Builder(
            name = "Code20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.94f, 4.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.38f, -0.6f)
                lineToRelative(-5.5f, 12.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.38f, 0.6f)
                lineToRelative(5.5f, -12.5f)
                close()
                moveToRelative(1.35f, 9.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.13f, -1.06f)
                lineTo(16.3f, 10f)
                lineToRelative(-2.14f, -2.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.18f, -0.9f)
                lineToRelative(2.5f, 3.24f)
                curveToRelative(0.21f, 0.27f, 0.21f, 0.65f, 0f, 0.92f)
                lineToRelative(-2.5f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.05f, 0.13f)
                close()
                moveToRelative(-8.58f, -7.7f)
                curveToRelative(0.33f, 0.26f, 0.39f, 0.73f, 0.13f, 1.06f)
                lineTo(3.7f, 10f)
                lineToRelative(2.14f, 2.8f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.18f, 0.9f)
                lineToRelative(-2.5f, -3.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -0.92f)
                lineToRelative(2.5f, -3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.05f, -0.13f)
                close()
            }
        }.build()
        return _Code20!!
    }

@Suppress("ObjectPropertyName")
private var _Code20: ImageVector? = null
