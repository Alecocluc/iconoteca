package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicOff28: ImageVector
    get() {
        if (_MicOff28 != null) {
            return _MicOff28!!
        }
        _MicOff28 = ImageVector.Builder(
            name = "MicOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 10.56f)
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(22.5f, 22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-5.35f, -5.35f)
                arcToRelative(7.97f, 7.97f, 0f, false, true, -4.62f, 2.04f)
                verticalLineToRelative(2.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.78f)
                arcTo(8f, 8f, 0f, false, true, 6f, 14.5f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(0.75f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 10.8f, 4.87f)
                lineToRelative(-1.41f, -1.42f)
                arcTo(4.5f, 4.5f, 0f, false, true, 9.5f, 14.5f)
                verticalLineToRelative(-3.94f)
                close()
                moveToRelative(6.32f, 6.32f)
                lineTo(11f, 12.06f)
                verticalLineToRelative(2.44f)
                arcToRelative(3f, 3f, 0f, false, false, 4.82f, 2.38f)
                close()
                moveTo(9.5f, 6.32f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(6.5f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                verticalLineToRelative(7.32f)
                lineToRelative(1.44f, 1.44f)
                curveToRelative(0.04f, -0.25f, 0.06f, -0.5f, 0.06f, -0.76f)
                verticalLineToRelative(-8f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, -0.18f)
                close()
                moveToRelative(10.55f, 10.55f)
                lineToRelative(1.14f, 1.14f)
                curveToRelative(0.52f, -1.06f, 0.81f, -2.25f, 0.81f, -3.51f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.84f, -0.16f, 1.64f, -0.45f, 2.37f)
                close()
            }
        }.build()
        return _MicOff28!!
    }

@Suppress("ObjectPropertyName")
private var _MicOff28: ImageVector? = null
