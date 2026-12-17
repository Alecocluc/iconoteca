package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Eyedropper16: ImageVector
    get() {
        if (_Eyedropper16 != null) {
            return _Eyedropper16!!
        }
        _Eyedropper16 = ImageVector.Builder(
            name = "Eyedropper16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.43f, 2.57f)
                arcTo(1.94f, 1.94f, 0f, false, true, 14f, 3.94f)
                arcToRelative(1.98f, 1.98f, 0f, false, true, -0.57f, 1.46f)
                lineToRelative(-0.7f, 0.7f)
                lineToRelative(0.25f, 0.26f)
                arcToRelative(1.14f, 1.14f, 0f, false, true, 0f, 1.6f)
                lineToRelative(-0.59f, 0.58f)
                arcToRelative(1.14f, 1.14f, 0f, false, true, -1.6f, 0f)
                lineToRelative(-0.25f, -0.25f)
                lineToRelative(-4.94f, 4.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                horizontalLineToRelative(-0.53f)
                lineToRelative(-1.29f, 0.55f)
                arcToRelative(1.03f, 1.03f, 0f, false, true, -1.35f, -1.35f)
                lineToRelative(0.55f, -1.29f)
                verticalLineToRelative(-0.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.35f)
                lineToRelative(4.94f, -4.95f)
                lineToRelative(-0.26f, -0.25f)
                arcToRelative(1.14f, 1.14f, 0f, false, true, 0f, -1.6f)
                lineToRelative(0.6f, -0.59f)
                arcToRelative(1.14f, 1.14f, 0f, false, true, 1.6f, 0f)
                lineToRelative(0.25f, 0.26f)
                lineToRelative(0.7f, -0.7f)
                arcTo(1.95f, 1.95f, 0f, false, true, 11.98f, 2f)
                arcToRelative(1.98f, 1.98f, 0f, false, true, 1.45f, 0.57f)
                close()
                moveToRelative(-5f, 3.6f)
                lineToRelative(-4.8f, 4.78f)
                verticalLineToRelative(0.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.03f, 0.2f)
                lineTo(3f, 12.96f)
                lineToRelative(1.41f, -0.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.2f, -0.04f)
                horizontalLineToRelative(0.43f)
                lineToRelative(4.79f, -4.79f)
                lineToRelative(-1.4f, -1.4f)
                close()
            }
        }.build()
        return _Eyedropper16!!
    }

@Suppress("ObjectPropertyName")
private var _Eyedropper16: ImageVector? = null
