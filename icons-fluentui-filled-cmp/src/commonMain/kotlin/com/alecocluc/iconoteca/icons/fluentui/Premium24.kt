package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Premium24: ImageVector
    get() {
        if (_Premium24 != null) {
            return _Premium24!!
        }
        _Premium24 = ImageVector.Builder(
            name = "Premium24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.83f, 0.44f)
                lineToRelative(0.06f, 0.11f)
                lineToRelative(3f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, -0.06f, 1.01f)
                lineToRelative(-0.09f, 0.1f)
                lineToRelative(-8.97f, 9.98f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, -0.89f, 0.35f)
                lineToRelative(-0.1f, -0.02f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, -0.54f, -0.32f)
                lineToRelative(-8.98f, -9.98f)
                arcToRelative(1f, 1f, 0f, false, true, -0.2f, -1f)
                lineToRelative(0.05f, -0.12f)
                lineToRelative(3f, -6f)
                arcToRelative(1f, 1f, 0f, false, true, 0.77f, -0.54f)
                lineTo(6f, 3f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(-3.42f, 8f)
                horizontalLineTo(9.42f)
                lineTo(12f, 17.34f)
                lineTo(14.58f, 11f)
                close()
                moveToRelative(4.17f, 0f)
                horizontalLineToRelative(-2.02f)
                lineToRelative(-1.66f, 4.09f)
                lineTo(18.75f, 11f)
                close()
                moveTo(7.26f, 11f)
                horizontalLineTo(5.25f)
                lineToRelative(3.67f, 4.09f)
                lineTo(7.26f, 11f)
                close()
                moveToRelative(1.36f, -6f)
                horizontalLineToRelative(-2f)
                lineToRelative(-2f, 4f)
                horizontalLineToRelative(2.7f)
                lineToRelative(1.3f, -4f)
                close()
                moveToRelative(4.65f, 0f)
                horizontalLineToRelative(-2.54f)
                lineToRelative(-1.3f, 4f)
                horizontalLineToRelative(5.14f)
                lineToRelative(-1.3f, -4f)
                close()
                moveToRelative(4.11f, 0f)
                horizontalLineToRelative(-2f)
                lineToRelative(1.3f, 4f)
                horizontalLineToRelative(2.7f)
                lineToRelative(-2f, -4f)
                close()
            }
        }.build()
        return _Premium24!!
    }

@Suppress("ObjectPropertyName")
private var _Premium24: ImageVector? = null
