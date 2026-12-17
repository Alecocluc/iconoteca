package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BoxSearch16: ImageVector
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
                moveTo(10.08f, 0.38f)
                arcToRelative(3f, 3f, 0f, false, false, -2.16f, 0f)
                lineToRelative(-4.96f, 1.9f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2f, 3.69f)
                verticalLineToRelative(2.58f)
                curveToRelative(0.32f, -0.12f, 0.65f, -0.2f, 1f, -0.23f)
                verticalLineTo(3.97f)
                lineToRelative(5.5f, 2.36f)
                verticalLineToRelative(7.05f)
                lineToRelative(0.44f, 0.44f)
                arcToRelative(3f, 3f, 0f, false, false, 1.14f, -0.2f)
                lineToRelative(4.96f, -1.9f)
                curveToRelative(0.58f, -0.23f, 0.96f, -0.79f, 0.96f, -1.4f)
                verticalLineTo(3.68f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.96f, -1.4f)
                lineTo(10.08f, 0.38f)
                close()
                moveToRelative(-1.8f, 0.93f)
                arcToRelative(2f, 2f, 0f, false, true, 1.44f, 0f)
                lineToRelative(4.72f, 1.82f)
                lineToRelative(-1.95f, 0.83f)
                lineToRelative(-5.6f, -2.12f)
                lineToRelative(1.4f, -0.53f)
                close()
                moveTo(9.5f, 6.33f)
                lineTo(15f, 3.97f)
                verticalLineToRelative(6.34f)
                curveToRelative(0f, 0.21f, -0.13f, 0.4f, -0.32f, 0.47f)
                lineToRelative(-4.96f, 1.9f)
                curveToRelative(-0.07f, 0.04f, -0.15f, 0.06f, -0.22f, 0.08f)
                verticalLineTo(6.33f)
                close()
                moveTo(9f, 5.46f)
                lineTo(3.56f, 3.13f)
                lineToRelative(1.94f, -0.75f)
                lineToRelative(5.66f, 2.15f)
                lineTo(9f, 5.46f)
                close()
                moveTo(3.5f, 14f)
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
