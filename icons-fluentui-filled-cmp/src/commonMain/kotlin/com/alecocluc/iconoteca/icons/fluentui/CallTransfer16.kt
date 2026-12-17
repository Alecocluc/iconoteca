package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallTransfer16: ImageVector
    get() {
        if (_CallTransfer16 != null) {
            return _CallTransfer16!!
        }
        _CallTransfer16 = ImageVector.Builder(
            name = "CallTransfer16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.83f, 6.04f)
                lineToRelative(-1.07f, 0.98f)
                arcToRelative(6.62f, 6.62f, 0f, false, false, 0.59f, 1.43f)
                arcToRelative(6.27f, 6.27f, 0f, false, false, 0.93f, 1.22f)
                lineToRelative(1.4f, -0.44f)
                arcToRelative(2f, 2f, 0f, false, true, 2.14f, 0.64f)
                lineToRelative(0.84f, 1.02f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -0.17f, 2.6f)
                curveToRelative(-1.32f, 1.22f, -3.37f, 1.55f, -4.8f, 0.24f)
                arcTo(15.9f, 15.9f, 0f, false, true, 1.9f, 5.5f)
                curveToRelative(-0.4f, -1.89f, 0.91f, -3.48f, 2.63f, -4f)
                curveToRelative(0.97f, -0.3f, 2f, 0.2f, 2.35f, 1.15f)
                lineToRelative(0.46f, 1.22f)
                arcToRelative(2f, 2f, 0f, false, true, -0.52f, 2.18f)
                close()
                moveTo(13.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(3.7f)
                lineToRelative(-2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(12.29f, 3f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(4f)
                close()
                moveTo(10f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(8.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
        }.build()
        return _CallTransfer16!!
    }

@Suppress("ObjectPropertyName")
private var _CallTransfer16: ImageVector? = null
