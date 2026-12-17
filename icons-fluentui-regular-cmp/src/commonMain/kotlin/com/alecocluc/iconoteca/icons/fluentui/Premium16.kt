package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Premium16: ImageVector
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
                moveTo(3.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, 0.28f)
                lineToRelative(-2f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, 0.54f)
                lineToRelative(6.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.78f, 0f)
                lineToRelative(6.5f, -8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, -0.54f)
                lineToRelative(-2f, -4f)
                arcTo(0.5f, 0.5f, 0f, false, false, 12.5f, 2f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(2.3f, 6f)
                lineToRelative(1.5f, -3f)
                horizontalLineToRelative(2.06f)
                lineToRelative(-0.75f, 3f)
                horizontalLineToRelative(-2.8f)
                close()
                moveToRelative(0.25f, 1f)
                horizontalLineToRelative(2.58f)
                lineToRelative(1.62f, 5.16f)
                lineTo(2.55f, 7f)
                close()
                moveToRelative(3.63f, 0f)
                horizontalLineToRelative(3.64f)
                lineTo(8f, 12.82f)
                lineTo(6.18f, 7f)
                close()
                moveToRelative(4.69f, 0f)
                horizontalLineToRelative(2.58f)
                lineToRelative(-4.2f, 5.16f)
                lineTo(10.87f, 7f)
                close()
                moveToRelative(2.82f, -1f)
                horizontalLineToRelative(-2.8f)
                lineToRelative(-0.75f, -3f)
                horizontalLineToRelative(2.05f)
                lineToRelative(1.5f, 3f)
                close()
                moveTo(9.86f, 6f)
                horizontalLineTo(6.14f)
                lineToRelative(0.75f, -3f)
                horizontalLineToRelative(2.22f)
                lineToRelative(0.75f, 3f)
                close()
            }
        }.build()
        return _Premium16!!
    }

@Suppress("ObjectPropertyName")
private var _Premium16: ImageVector? = null
