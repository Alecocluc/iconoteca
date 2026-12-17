package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Important32: ImageVector
    get() {
        if (_Important32 != null) {
            return _Important32!!
        }
        _Important32 = ImageVector.Builder(
            name = "Important32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                curveToRelative(0f, 3.52f, 1.99f, 8.54f, 3.16f, 11.19f)
                arcTo(3.08f, 3.08f, 0f, false, false, 16f, 21f)
                curveToRelative(1.23f, 0f, 2.35f, -0.69f, 2.84f, -1.81f)
                curveTo(20.01f, 16.54f, 22f, 11.52f, 22f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                close()
                moveToRelative(-5f, 6f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                curveToRelative(0f, 1.6f, -0.46f, 3.62f, -1.1f, 5.62f)
                arcToRelative(52.43f, 52.43f, 0f, false, true, -1.97f, 5.17f)
                arcTo(2.08f, 2.08f, 0f, false, true, 16f, 20f)
                curveToRelative(-0.85f, 0f, -1.6f, -0.48f, -1.93f, -1.21f)
                arcToRelative(52.43f, 52.43f, 0f, false, true, -1.98f, -5.17f)
                curveTo(11.46f, 11.62f, 11f, 9.6f, 11f, 8f)
                close()
                moveToRelative(8f, 19f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
            }
        }.build()
        return _Important32!!
    }

@Suppress("ObjectPropertyName")
private var _Important32: ImageVector? = null
