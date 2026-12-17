package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Code20: ImageVector
    get() {
        if (_Code20 != null) {
            return _Code20!!
        }
        _Code20 = ImageVector.Builder(
            name = "Code20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.97f, 3.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.94f, -0.36f)
                lineToRelative(-5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.94f, 0.36f)
                lineToRelative(5f, -13f)
                close()
                moveTo(5.83f, 6.12f)
                curveToRelative(0.2f, 0.18f, 0.23f, 0.5f, 0.05f, 0.7f)
                lineTo(3.16f, 10f)
                lineToRelative(2.72f, 3.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0.66f)
                lineToRelative(-3f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.66f)
                lineToRelative(3f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.05f)
                close()
                moveToRelative(8.34f, 8.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.05f, -0.7f)
                lineToRelative(2.72f, -3.18f)
                lineToRelative(-2.72f, -3.17f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.76f, -0.66f)
                lineToRelative(3f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.66f)
                lineToRelative(-3f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.05f)
                close()
            }
        }.build()
        return _Code20!!
    }

@Suppress("ObjectPropertyName")
private var _Code20: ImageVector? = null
