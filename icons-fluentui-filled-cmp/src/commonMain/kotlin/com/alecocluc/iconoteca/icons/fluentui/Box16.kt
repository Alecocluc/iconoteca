package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Box16: ImageVector
    get() {
        if (_Box16 != null) {
            return _Box16!!
        }
        _Box16 = ImageVector.Builder(
            name = "Box16",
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
                lineTo(8.5f, 7.33f)
                verticalLineToRelative(7.45f)
                arcToRelative(3f, 3f, 0f, false, false, 0.58f, -0.16f)
                lineToRelative(4.96f, -1.9f)
                curveToRelative(0.58f, -0.23f, 0.96f, -0.79f, 0.96f, -1.4f)
                verticalLineTo(4.54f)
                close()
                moveTo(7.5f, 14.78f)
                verticalLineTo(7.33f)
                lineTo(1f, 4.55f)
                verticalLineToRelative(6.76f)
                curveToRelative(0f, 0.62f, 0.38f, 1.18f, 0.96f, 1.4f)
                lineToRelative(4.96f, 1.91f)
                arcToRelative(3f, 3f, 0f, false, false, 0.58f, 0.16f)
                close()
            }
        }.build()
        return _Box16!!
    }

@Suppress("ObjectPropertyName")
private var _Box16: ImageVector? = null
