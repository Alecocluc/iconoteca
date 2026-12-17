package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicSync32: ImageVector
    get() {
        if (_MicSync32 != null) {
            return _MicSync32!!
        }
        _MicSync32 = ImageVector.Builder(
            name = "MicSync32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 15.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveTo(6f, 15f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                arcToRelative(8f, 8f, 0f, false, false, 7.05f, 7.94f)
                curveToRelative(0.18f, 1.78f, 0.89f, 3.4f, 1.95f, 4.71f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3.05f)
                arcTo(10f, 10f, 0f, false, true, 5f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(12.25f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 6.52f, 1.67f)
                curveToRelative(0.4f, -0.27f, 0.4f, -0.82f, 0.06f, -1.15f)
                curveToRelative(-0.25f, -0.25f, -0.66f, -0.25f, -0.96f, -0.06f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -4.22f, -1.02f)
                horizontalLineToRelative(0.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(23f, 18.5f)
                curveToRelative(-1.06f, 0f, -2.03f, 0.36f, -2.8f, 0.97f)
                curveToRelative(-0.43f, 0.35f, -0.28f, 0.99f, 0.2f, 1.23f)
                curveToRelative(0.26f, 0.13f, 0.57f, 0.07f, 0.8f, -0.1f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 4.4f, 0.9f)
                horizontalLineToRelative(-0.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4f, -2.44f)
                close()
                moveTo(15f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineToRelative(6.23f)
                curveToRelative(-0.7f, 0.15f, -1.37f, 0.4f, -2f, 0.7f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 3.52f, 3.97f)
                arcToRelative(8.94f, 8.94f, 0f, false, false, -0.45f, 1.96f)
                arcTo(6f, 6f, 0f, false, true, 9f, 16f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                close()
            }
        }.build()
        return _MicSync32!!
    }

@Suppress("ObjectPropertyName")
private var _MicSync32: ImageVector? = null
