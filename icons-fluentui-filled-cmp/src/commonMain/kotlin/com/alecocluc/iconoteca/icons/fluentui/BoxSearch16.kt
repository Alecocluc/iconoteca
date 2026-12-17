package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoxSearch16: ImageVector
    get() {
        if (_BoxSearch16 != null) {
            return _BoxSearch16!!
        }
        _BoxSearch16 = ImageVector.Builder(
            name = "BoxSearch16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.65f, 4.32f)
                lineTo(5.04f, 1.5f)
                lineToRelative(-2.08f, 0.8f)
                curveToRelative(-0.2f, 0.08f, -0.39f, 0.2f, -0.53f, 0.35f)
                lineTo(9f, 5.46f)
                lineToRelative(2.65f, -1.14f)
                close()
                moveTo(7.92f, 0.38f)
                lineToRelative(-1.55f, 0.6f)
                lineToRelative(6.55f, 2.8f)
                lineToRelative(2.65f, -1.14f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.53f, -0.35f)
                lineTo(10.08f, 0.38f)
                arcToRelative(3f, 3f, 0f, false, false, -2.16f, 0f)
                close()
                moveTo(9.5f, 6.33f)
                lineTo(16f, 3.55f)
                verticalLineToRelative(6.76f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.96f, 1.4f)
                lineToRelative(-4.96f, 1.91f)
                arcToRelative(3f, 3f, 0f, false, true, -0.58f, 0.16f)
                verticalLineTo(6.33f)
                close()
                moveToRelative(-1f, 4.17f)
                verticalLineTo(6.33f)
                lineTo(2f, 3.55f)
                verticalLineToRelative(2.71f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3.5f, 6f)
                curveToRelative(2.76f, 0f, 5f, 2.01f, 5f, 4.5f)
                close()
                moveToRelative(-5f, 3.5f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(6.3f, 12.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 3.5f, 14f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _BoxSearch16!!
    }

@Suppress("ObjectPropertyName")
private var _BoxSearch16: ImageVector? = null
