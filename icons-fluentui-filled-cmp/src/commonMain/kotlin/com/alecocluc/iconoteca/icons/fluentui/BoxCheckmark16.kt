package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoxCheckmark16: ImageVector
    get() {
        if (_BoxCheckmark16 != null) {
            return _BoxCheckmark16!!
        }
        _BoxCheckmark16 = ImageVector.Builder(
            name = "BoxCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4.04f, 2.49f)
                lineToRelative(6.6f, 2.83f)
                lineTo(8f, 6.46f)
                lineTo(1.43f, 3.64f)
                curveToRelative(0.14f, -0.15f, 0.33f, -0.27f, 0.53f, -0.35f)
                lineToRelative(2.08f, -0.8f)
                close()
                moveToRelative(1.33f, -0.52f)
                lineToRelative(1.55f, -0.6f)
                arcToRelative(3f, 3f, 0f, false, true, 2.16f, 0f)
                lineToRelative(4.96f, 1.92f)
                curveToRelative(0.2f, 0.08f, 0.39f, 0.2f, 0.53f, 0.35f)
                lineToRelative(-2.65f, 1.14f)
                lineToRelative(-6.55f, -2.8f)
                close()
                moveTo(15f, 4.55f)
                lineTo(11.6f, 6f)
                curveToRelative(1.3f, 0.02f, 2.47f, 0.5f, 3.4f, 1.26f)
                verticalLineTo(4.55f)
                close()
                moveTo(7.5f, 7.33f)
                verticalLineToRelative(0.4f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -0.51f, 6.92f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, -0.07f, -0.03f)
                lineToRelative(-4.96f, -1.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.96f, -1.4f)
                verticalLineTo(4.54f)
                lineToRelative(6.5f, 2.78f)
                close()
                moveTo(16f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-5.15f, 1.85f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _BoxCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _BoxCheckmark16: ImageVector? = null
