package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Premium16: ImageVector
    get() {
        if (_Premium16 != null) {
            return _Premium16!!
        }
        _Premium16 = ImageVector.Builder(
            name = "Premium16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.66f, 0.4f)
                lineToRelative(-2f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.07f, 0.81f)
                lineToRelative(6.25f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.18f, 0f)
                lineToRelative(6.25f, -8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.07f, -0.81f)
                lineToRelative(-2f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.66f, -0.4f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(-0.88f, 4f)
                lineTo(4.2f, 3.5f)
                horizontalLineToRelative(1.28f)
                lineTo(4.85f, 6f)
                horizontalLineTo(2.87f)
                close()
                moveToRelative(0.61f, 1.5f)
                horizontalLineToRelative(1.55f)
                lineToRelative(1.03f, 3.3f)
                lineToRelative(-2.58f, -3.3f)
                close()
                moveToRelative(3.12f, 0f)
                horizontalLineToRelative(2.8f)
                lineTo(8f, 11.99f)
                lineTo(6.6f, 7.5f)
                close()
                moveToRelative(4.37f, 0f)
                horizontalLineToRelative(1.55f)
                lineToRelative(-2.58f, 3.3f)
                lineToRelative(1.03f, -3.3f)
                close()
                moveTo(13.13f, 6f)
                horizontalLineToRelative(-1.98f)
                lineToRelative(-0.63f, -2.5f)
                horizontalLineToRelative(1.28f)
                lineTo(13.13f, 6f)
                close()
                moveTo(9.6f, 6f)
                horizontalLineTo(6.4f)
                lineToRelative(0.62f, -2.5f)
                horizontalLineToRelative(1.96f)
                lineTo(9.6f, 6f)
                close()
            }
        }.build()
        return _Premium16!!
    }

@Suppress("ObjectPropertyName")
private var _Premium16: ImageVector? = null
