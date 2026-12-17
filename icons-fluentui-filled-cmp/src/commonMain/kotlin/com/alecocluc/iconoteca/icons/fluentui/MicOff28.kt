package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicOff28: ImageVector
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
                moveTo(19.31f, 18.25f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(7.28f, 7.28f)
                verticalLineToRelative(3.94f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 7.39f, 3.45f)
                lineToRelative(1.42f, 1.42f)
                arcTo(6.5f, 6.5f, 0f, false, true, 7.5f, 14.5f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.51f, 0f)
                verticalLineToRelative(0.75f)
                arcToRelative(8f, 8f, 0f, false, false, 7.25f, 7.97f)
                verticalLineToRelative(2.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.78f)
                arcToRelative(7.97f, 7.97f, 0f, false, false, 4.62f, -2.04f)
                lineToRelative(5.35f, 5.35f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.06f)
                lineToRelative(-5.4f, -5.4f)
                lineToRelative(-1.07f, -1.07f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.2f, 18f)
                curveToRelative(0.5f, -1.05f, 0.8f, -2.24f, 0.8f, -3.5f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.84f, -0.16f, 1.64f, -0.45f, 2.37f)
                lineToRelative(1.14f, 1.14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.44f, 15.26f)
                curveToRelative(0.04f, -0.25f, 0.06f, -0.5f, 0.06f, -0.76f)
                verticalLineToRelative(-8f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, -0.18f)
                lineToRelative(8.94f, 8.94f)
                close()
            }
        }.build()
        return _MicOff28!!
    }

@Suppress("ObjectPropertyName")
private var _MicOff28: ImageVector? = null
