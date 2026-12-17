package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallTransfer32: ImageVector
    get() {
        if (_CallTransfer32 != null) {
            return _CallTransfer32!!
        }
        _CallTransfer32 = ImageVector.Builder(
            name = "CallTransfer32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(5.41f)
                lineToRelative(-4.8f, 4.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineTo(26.58f, 4f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(-7.49f, 11.05f)
                lineToRelative(2.15f, -1.97f)
                arcToRelative(4f, 4f, 0f, false, false, 1.04f, -4.35f)
                lineToRelative(-0.92f, -2.45f)
                arcToRelative(3.83f, 3.83f, 0f, false, false, -4.7f, -2.32f)
                curveTo(5.63f, 4f, 3f, 7.2f, 3.81f, 10.99f)
                arcToRelative(31.8f, 31.8f, 0f, false, false, 9.55f, 16.48f)
                curveToRelative(2.86f, 2.6f, 6.96f, 1.96f, 9.6f, -0.5f)
                arcToRelative(3.8f, 3.8f, 0f, false, false, 0.34f, -5.2f)
                lineToRelative(-1.68f, -2.04f)
                arcToRelative(4f, 4f, 0f, false, false, -4.29f, -1.27f)
                lineToRelative(-2.77f, 0.87f)
                arcToRelative(13.3f, 13.3f, 0f, false, true, -1.88f, -2.44f)
                arcToRelative(12.53f, 12.53f, 0f, false, true, -1.18f, -2.84f)
                close()
                moveTo(21f, 12f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _CallTransfer32!!
    }

@Suppress("ObjectPropertyName")
private var _CallTransfer32: ImageVector? = null
