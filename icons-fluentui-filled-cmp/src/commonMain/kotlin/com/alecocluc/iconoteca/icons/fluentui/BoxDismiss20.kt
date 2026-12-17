package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoxDismiss20: ImageVector
    get() {
        if (_BoxDismiss20 != null) {
            return _BoxDismiss20!!
        }
        _BoxDismiss20 = ImageVector.Builder(
            name = "BoxDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.42f, 5f)
                lineTo(14.38f, 6.2f)
                lineToRelative(-7.5f, -3f)
                lineToRelative(1.82f, -0.73f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.6f, 0f)
                lineToRelative(5.76f, 2.3f)
                curveToRelative(0.13f, 0.06f, 0.25f, 0.13f, 0.36f, 0.21f)
                close()
                moveTo(10f, 7.95f)
                lineToRelative(3.03f, -1.21f)
                lineToRelative(-7.5f, -3f)
                lineToRelative(-2.59f, 1.03f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.36f, 0.21f)
                lineTo(10f, 7.96f)
                close()
                moveToRelative(-7.96f, -2.1f)
                curveToRelative(-0.03f, 0.1f, -0.04f, 0.2f, -0.04f, 0.32f)
                verticalLineToRelative(7.64f)
                curveToRelative(0f, 0.62f, 0.37f, 1.17f, 0.94f, 1.4f)
                lineToRelative(5.76f, 2.3f)
                curveToRelative(0.26f, 0.1f, 0.53f, 0.17f, 0.8f, 0.21f)
                verticalLineToRelative(-0.94f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, 0f, -4.58f)
                verticalLineTo(8.84f)
                lineTo(2.04f, 5.85f)
                close()
                moveTo(18f, 6.17f)
                verticalLineToRelative(4.08f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -7.5f, 0.46f)
                verticalLineTo(8.84f)
                lineToRelative(7.46f, -2.99f)
                curveToRelative(0.03f, 0.1f, 0.04f, 0.22f, 0.04f, 0.33f)
                close()
                moveToRelative(1f, 8.32f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.15f, 1.14f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _BoxDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _BoxDismiss20: ImageVector? = null
