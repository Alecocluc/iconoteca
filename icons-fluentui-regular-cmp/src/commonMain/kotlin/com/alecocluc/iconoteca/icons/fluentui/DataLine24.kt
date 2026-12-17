package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataLine24: ImageVector
    get() {
        if (_DataLine24 != null) {
            return _DataLine24!!
        }
        _DataLine24 = ImageVector.Builder(
            name = "DataLine24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(16f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, 2.52f, 2.96f)
                lineToRelative(-2.03f, 3.36f)
                arcToRelative(3f, 3f, 0f, false, true, -4.75f, 3.65f)
                lineTo(8f, 17.84f)
                verticalLineTo(18f)
                arcToRelative(3f, 3f, 0f, true, true, -0.47f, -1.6f)
                lineToRelative(3.54f, -1.77f)
                arcTo(3.01f, 3.01f, 0f, false, true, 14f, 11f)
                curveToRelative(0.48f, 0f, 0.94f, 0.11f, 1.34f, 0.32f)
                lineToRelative(1.8f, -2.97f)
                arcTo(3f, 3f, 0f, false, true, 16f, 6f)
                close()
                moveToRelative(-2f, 6.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(-9f, 4f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _DataLine24!!
    }

@Suppress("ObjectPropertyName")
private var _DataLine24: ImageVector? = null
