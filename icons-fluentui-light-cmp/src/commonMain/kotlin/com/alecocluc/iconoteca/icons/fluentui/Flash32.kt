package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Flash32: ImageVector
    get() {
        if (_Flash32 != null) {
            return _Flash32!!
        }
        _Flash32 = ImageVector.Builder(
            name = "Flash32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.1f, 3.37f)
                arcTo(2f, 2f, 0f, false, true, 12f, 2f)
                horizontalLineToRelative(9f)
                arcToRelative(2f, 2f, 0f, false, true, 1.85f, 2.74f)
                lineTo(20.75f, 10f)
                horizontalLineToRelative(3.51f)
                curveToRelative(1.48f, 0f, 2.3f, 1.72f, 1.35f, 2.86f)
                lineTo(12.17f, 29.14f)
                arcToRelative(2.36f, 2.36f, 0f, false, true, -4.1f, -2.1f)
                lineTo(10.46f, 18f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -1.9f, -2.63f)
                lineToRelative(4f, -12f)
                close()
                moveTo(12f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.95f, 0.68f)
                lineToRelative(-4f, 12f)
                arcTo(1f, 1f, 0f, false, false, 8f, 17f)
                horizontalLineToRelative(3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.48f, 0.63f)
                lineTo(9.04f, 27.3f)
                arcToRelative(1.36f, 1.36f, 0f, false, false, 2.36f, 1.2f)
                lineToRelative(13.44f, -16.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.58f, -1.23f)
                horizontalLineToRelative(-4.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, -0.69f)
                lineToRelative(2.37f, -5.94f)
                arcTo(1f, 1f, 0f, false, false, 21f, 3f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _Flash32!!
    }

@Suppress("ObjectPropertyName")
private var _Flash32: ImageVector? = null
