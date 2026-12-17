package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flashlight20: ImageVector
    get() {
        if (_Flashlight20 != null) {
            return _Flashlight20!!
        }
        _Flashlight20 = ImageVector.Builder(
            name = "Flashlight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.96f, 1.17f)
                curveToRelative(0.27f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.83f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-0.83f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(3.9f, 0.98f)
                curveToRelative(0.19f, 0.2f, 0.19f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.71f, -0.7f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(7f, 5.2f)
                verticalLineToRelative(2.58f)
                lineToRelative(5.2f, 5.2f)
                horizontalLineToRelative(2.6f)
                lineTo(7f, 5.22f)
                close()
                moveToRelative(8.7f, 7.29f)
                lineToRelative(1.1f, -1.09f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.82f)
                lineTo(11.4f, 3.2f)
                arcToRelative(2f, 2f, 0f, false, false, -2.82f, 0f)
                lineTo(7.5f, 4.29f)
                lineToRelative(8.2f, 8.2f)
                close()
                moveToRelative(-4.7f, 0.7f)
                lineTo(6.8f, 9f)
                lineToRelative(-4.1f, 4.09f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.82f)
                lineTo(4.1f, 17.3f)
                arcToRelative(2f, 2f, 0f, false, false, 2.82f, 0f)
                lineTo(11f, 13.21f)
                close()
                moveToRelative(-3.15f, -0.35f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                close()
                moveTo(17f, 6.05f)
                curveToRelative(0f, -0.29f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(0.83f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-0.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _Flashlight20!!
    }

@Suppress("ObjectPropertyName")
private var _Flashlight20: ImageVector? = null
