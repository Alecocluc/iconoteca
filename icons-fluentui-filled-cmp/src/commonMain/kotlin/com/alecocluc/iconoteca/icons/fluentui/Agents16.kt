package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Agents16: ImageVector
    get() {
        if (_Agents16 != null) {
            return _Agents16!!
        }
        _Agents16 = ImageVector.Builder(
            name = "Agents16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.06f, 2.75f)
                curveToRelative(0.08f, -0.28f, 0.21f, -0.53f, 0.38f, -0.75f)
                horizontalLineTo(5.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.3f, 0.75f)
                lineToRelative(-2.6f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 1.5f)
                lineToRelative(2.31f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.61f, 14f)
                arcTo(1.5f, 1.5f, 0f, false, false, 7f, 12.95f)
                lineToRelative(3.03f, -9.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.96f, 0.3f)
                lineToRelative(-3.04f, 9.6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.38f, 0.75f)
                horizontalLineToRelative(3.34f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.3f, -0.75f)
                lineToRelative(2.6f, -4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -1.5f)
                lineToRelative(-2.31f, -4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.39f, 2f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9f, 3.05f)
                lineToRelative(-3.03f, 9.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.96f, -0.3f)
                lineToRelative(3.04f, -9.6f)
                close()
            }
        }.build()
        return _Agents16!!
    }

@Suppress("ObjectPropertyName")
private var _Agents16: ImageVector? = null
