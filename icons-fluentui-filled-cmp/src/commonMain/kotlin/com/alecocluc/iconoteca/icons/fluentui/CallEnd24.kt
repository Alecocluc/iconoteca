package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallEnd24: ImageVector
    get() {
        if (_CallEnd24 != null) {
            return _CallEnd24!!
        }
        _CallEnd24 = ImageVector.Builder(
            name = "CallEnd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.95f, 13f)
                lineToRelative(-0.2f, 1.03f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, -2.12f, 1.52f)
                lineToRelative(-2.05f, -0.2f)
                arcToRelative(2.16f, 2.16f, 0f, false, true, -1.87f, -1.56f)
                lineToRelative(-0.64f, -2.36f)
                arcToRelative(8.1f, 8.1f, 0f, false, false, -6.23f, 0.18f)
                lineToRelative(-0.39f, 2.21f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -1.7f, 1.55f)
                lineToRelative(-2.04f, 0.2f)
                arcToRelative(2.17f, 2.17f, 0f, false, true, -2.28f, -1.5f)
                lineToRelative(-0.3f, -1.05f)
                arcToRelative(2.82f, 2.82f, 0f, false, true, 0.71f, -2.85f)
                curveToRelative(1.78f, -1.73f, 4.75f, -2.6f, 8.9f, -2.6f)
                curveToRelative(4.17f, 0f, 7.23f, 0.86f, 9.2f, 2.59f)
                curveToRelative(0.82f, 0.73f, 1.2f, 1.8f, 1f, 2.83f)
                close()
            }
        }.build()
        return _CallEnd24!!
    }

@Suppress("ObjectPropertyName")
private var _CallEnd24: ImageVector? = null
