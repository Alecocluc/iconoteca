package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Color16: ImageVector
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
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                curveToRelative(0f, 1.58f, -0.33f, 3.05f, -0.98f, 4.15f)
                curveTo(12.35f, 13.25f, 11.33f, 14f, 10f, 14f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                curveToRelative(-0.28f, 0f, -0.4f, 0.1f, -0.65f, 0.35f)
                lineToRelative(-0.01f, 0.02f)
                curveToRelative(-0.25f, 0.25f, -0.63f, 0.63f, -1.34f, 0.63f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveToRelative(5.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(2.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveTo(11.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveTo(11f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(-0.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
            }
        }.build()
        return _Color16!!
    }

@Suppress("ObjectPropertyName")
private var _Color16: ImageVector? = null
