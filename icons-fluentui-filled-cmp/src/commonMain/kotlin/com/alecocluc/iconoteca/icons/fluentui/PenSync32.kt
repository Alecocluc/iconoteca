package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PenSync32: ImageVector
    get() {
        if (_PenSync32 != null) {
            return _PenSync32!!
        }
        _PenSync32 = ImageVector.Builder(
            name = "PenSync32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.65f, 3.43f)
                arcToRelative(4.89f, 4.89f, 0f, true, true, 6.91f, 6.92f)
                lineToRelative(-4.01f, 4.02f)
                arcToRelative(9f, 9f, 0f, false, false, -11.18f, 11.18f)
                lineToRelative(-2.1f, 2.1f)
                curveToRelative(-0.5f, 0.5f, -1.14f, 0.85f, -1.84f, 1f)
                lineToRelative(-6.22f, 1.33f)
                arcToRelative(1f, 1f, 0f, false, true, -1.19f, -1.19f)
                lineToRelative(1.34f, -6.22f)
                curveToRelative(0.14f, -0.7f, 0.5f, -1.34f, 1f, -1.84f)
                lineToRelative(17.29f, -17.3f)
                close()
                moveTo(29.5f, 23f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
                moveToRelative(-2.75f, 0f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -6.8f, -1.47f)
                curveToRelative(-0.43f, 0.35f, -0.28f, 0.99f, 0.2f, 1.23f)
                curveToRelative(0.26f, 0.13f, 0.57f, 0.07f, 0.8f, -0.1f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 4.4f, 0.9f)
                horizontalLineToRelative(-0.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-2.17f, 2.58f)
                curveToRelative(-0.26f, -0.26f, -0.66f, -0.25f, -0.96f, -0.06f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -4.22f, -1.02f)
                horizontalLineToRelative(0.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 6.52f, 1.67f)
                curveToRelative(0.4f, -0.27f, 0.4f, -0.82f, 0.06f, -1.15f)
                close()
            }
        }.build()
        return _PenSync32!!
    }

@Suppress("ObjectPropertyName")
private var _PenSync32: ImageVector? = null
