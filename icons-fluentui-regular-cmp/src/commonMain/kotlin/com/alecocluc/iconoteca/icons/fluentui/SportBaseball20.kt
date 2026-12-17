package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SportBaseball20: ImageVector
    get() {
        if (_SportBaseball20 != null) {
            return _SportBaseball20!!
        }
        _SportBaseball20 = ImageVector.Builder(
            name = "SportBaseball20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.61f, 5.53f)
                arcToRelative(6.99f, 6.99f, 0f, false, true, 10.78f, 0f)
                curveToRelative(-0.64f, 0.38f, -1.33f, 0.7f, -2.05f, 0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.32f, 0.95f)
                curveToRelative(0.81f, -0.27f, 1.59f, -0.64f, 2.31f, -1.08f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, 0f, 7.33f)
                curveToRelative(-0.73f, -0.44f, -1.5f, -0.8f, -2.31f, -1.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.32f, 0.95f)
                curveToRelative(0.72f, 0.24f, 1.4f, 0.56f, 2.04f, 0.94f)
                arcToRelative(6.99f, 6.99f, 0f, false, true, -10.76f, 0f)
                curveToRelative(0.64f, -0.38f, 1.32f, -0.7f, 2.04f, -0.94f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.32f, -0.95f)
                curveToRelative(-0.81f, 0.28f, -1.58f, 0.64f, -2.3f, 1.08f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, -0.01f, -7.33f)
                curveToRelative(0.72f, 0.44f, 1.5f, 0.8f, 2.31f, 1.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.32f, -0.95f)
                curveToRelative(-0.72f, -0.24f, -1.4f, -0.56f, -2.05f, -0.94f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(8.57f, 6.92f)
                arcToRelative(10.6f, 10.6f, 0f, false, false, 2.86f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.14f, 0.99f)
                arcToRelative(11.6f, 11.6f, 0f, false, true, -3.14f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.14f, -1f)
                close()
                moveToRelative(0f, 6.18f)
                arcToRelative(10.6f, 10.6f, 0f, false, true, 2.86f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.14f, -1f)
                arcToRelative(11.6f, 11.6f, 0f, false, false, -3.14f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.14f, 1f)
                close()
            }
        }.build()
        return _SportBaseball20!!
    }

@Suppress("ObjectPropertyName")
private var _SportBaseball20: ImageVector? = null
