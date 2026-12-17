package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Gavel20: ImageVector
    get() {
        if (_Gavel20 != null) {
            return _Gavel20!!
        }
        _Gavel20 = ImageVector.Builder(
            name = "Gavel20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.67f, 7.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.23f, -2.3f)
                lineToRelative(2.84f, -2.85f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.28f, 0.19f)
                lineToRelative(0.47f, 0.65f)
                lineTo(7.3f, 8.01f)
                lineToRelative(-0.63f, -0.42f)
                close()
                moveToRelative(1.48f, 1f)
                lineToRelative(4.47f, -4.49f)
                lineToRelative(1.33f, 1.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, 0.11f)
                lineToRelative(1.85f, 1.33f)
                lineToRelative(-4.48f, 4.47f)
                lineToRelative(-1.26f, -1.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, -0.14f)
                lineTo(8.15f, 8.58f)
                close()
                moveToRelative(3.84f, 4.11f)
                lineToRelative(4.73f, -4.73f)
                lineToRelative(0.65f, 0.47f)
                curveToRelative(0.75f, 0.54f, 0.84f, 1.63f, 0.19f, 2.28f)
                lineToRelative(-2.84f, 2.84f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.31f, -0.23f)
                lineToRelative(-0.42f, -0.63f)
                close()
                moveToRelative(-3.8f, -2.89f)
                lineTo(2.4f, 15.6f)
                arcToRelative(1.41f, 1.41f, 0f, true, false, 2f, 2f)
                lineToRelative(5.78f, -5.78f)
                lineToRelative(-0.8f, -1.2f)
                lineToRelative(-1.2f, -0.8f)
                close()
                moveTo(12f, 16.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _Gavel20!!
    }

@Suppress("ObjectPropertyName")
private var _Gavel20: ImageVector? = null
