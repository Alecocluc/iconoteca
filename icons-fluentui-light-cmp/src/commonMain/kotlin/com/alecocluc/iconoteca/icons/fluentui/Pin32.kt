package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Pin32: ImageVector
    get() {
        if (_Pin32 != null) {
            return _Pin32!!
        }
        _Pin32 = ImageVector.Builder(
            name = "Pin32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.25f, 3.16f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -5.62f, 0.8f)
                lineToRelative(-3.69f, 7.07f)
                curveToRelative(-0.18f, 0.36f, -0.5f, 0.62f, -0.88f, 0.74f)
                lineToRelative(-5.63f, 1.76f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.61f, 2.5f)
                lineToRelative(4.72f, 4.72f)
                lineTo(4f, 27.29f)
                verticalLineTo(28f)
                horizontalLineToRelative(0.7f)
                lineToRelative(6.55f, -6.54f)
                lineToRelative(4.73f, 4.72f)
                curveToRelative(0.8f, 0.8f, 2.15f, 0.47f, 2.49f, -0.6f)
                lineToRelative(1.75f, -5.6f)
                curveToRelative(0.12f, -0.4f, 0.4f, -0.73f, 0.78f, -0.9f)
                lineToRelative(6.97f, -3.34f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 1.01f, -5.58f)
                lineToRelative(-6.73f, -7f)
                close()
                moveToRelative(-4.74f, 1.27f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.02f, -0.58f)
                lineToRelative(6.73f, 7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.72f, 4f)
                lineToRelative(-6.97f, 3.32f)
                curveToRelative(-0.63f, 0.3f, -1.1f, 0.85f, -1.3f, 1.51f)
                lineToRelative(-1.75f, 5.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.84f, 0.2f)
                lineTo(6.52f, 15.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.2f, -0.84f)
                lineToRelative(5.64f, -1.76f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.47f, -1.22f)
                lineToRelative(3.68f, -7.07f)
                close()
            }
        }.build()
        return _Pin32!!
    }

@Suppress("ObjectPropertyName")
private var _Pin32: ImageVector? = null
