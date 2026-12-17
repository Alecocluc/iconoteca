package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallDismiss20: ImageVector
    get() {
        if (_CallDismiss20 != null) {
            return _CallDismiss20!!
        }
        _CallDismiss20 = ImageVector.Builder(
            name = "CallDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.54f, 2.12f)
                arcToRelative(4.1f, 4.1f, 0f, false, false, -2.99f, 0.32f)
                arcToRelative(2.87f, 2.87f, 0f, false, false, -1.5f, 2.5f)
                curveToRelative(-0.06f, 1.8f, 0.36f, 4.22f, 2.02f, 7.06f)
                arcTo(16.28f, 16.28f, 0f, false, false, 9f, 17.48f)
                curveToRelative(0.94f, 0.63f, 1.99f, 0.65f, 2.88f, 0.24f)
                arcToRelative(3.9f, 3.9f, 0f, false, false, 1.96f, -2.22f)
                curveToRelative(0.2f, -0.5f, 0.15f, -1.06f, -0.12f, -1.53f)
                lineToRelative(-0.8f, -1.44f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.44f, -0.94f)
                lineToRelative(-0.44f, 0.26f)
                curveToRelative(-0.35f, 0.2f, -0.7f, 0.15f, -0.9f, -0.05f)
                arcToRelative(6.83f, 6.83f, 0f, false, true, -1.5f, -2.58f)
                curveToRelative(-0.08f, -0.25f, 0.04f, -0.56f, 0.36f, -0.77f)
                lineToRelative(0.8f, -0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.82f, -3.36f)
                lineToRelative(-0.9f, -1.56f)
                curveToRelative(-0.25f, -0.46f, -0.69f, -0.79f, -1.2f, -0.91f)
                close()
                moveToRelative(11.31f, 0.03f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(15.21f, 5.5f)
                lineToRelative(2.64f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(14.5f, 6.21f)
                lineToRelative(-2.65f, 2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(2.64f, -2.65f)
                lineToRelative(-2.64f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2.65f, 2.64f)
                lineToRelative(2.65f, -2.64f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _CallDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _CallDismiss20: ImageVector? = null
