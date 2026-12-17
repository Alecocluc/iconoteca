package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Color16: ImageVector
    get() {
        if (_Color16 != null) {
            return _Color16!!
        }
        _Color16 = ImageVector.Builder(
            name = "Color16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(2.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(11.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(11f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(-0.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                curveToRelative(0.7f, 0f, 1.09f, -0.38f, 1.34f, -0.63f)
                lineToRelative(0.01f, -0.02f)
                curveTo(5.6f, 9.11f, 5.72f, 9f, 6f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                curveToRelative(1.33f, 0f, 2.35f, -0.75f, 3.02f, -1.85f)
                curveToRelative(0.65f, -1.1f, 0.98f, -2.57f, 0.98f, -4.15f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                close()
                moveTo(3f, 8f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                curveToRelative(0f, 1.46f, -0.3f, 2.74f, -0.84f, 3.63f)
                curveTo(11.63f, 12.52f, 10.9f, 13f, 10f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                curveToRelative(-0.7f, 0f, -1.09f, 0.38f, -1.34f, 0.63f)
                lineToRelative(-0.01f, 0.02f)
                curveTo(4.4f, 8.89f, 4.28f, 9f, 4f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _Color16!!
    }

@Suppress("ObjectPropertyName")
private var _Color16: ImageVector? = null
