package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cart20: ImageVector
    get() {
        if (_Cart20 != null) {
            return _Cart20!!
        }
        _Cart20 = ImageVector.Builder(
            name = "Cart20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(0.44f)
                curveToRelative(0.72f, 0f, 1.14f, 0.47f, 1.38f, 0.94f)
                curveToRelative(0.17f, 0.32f, 0.29f, 0.72f, 0.39f, 1.06f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 0.96f, 1.27f)
                lineToRelative(-1.5f, 5.28f)
                arcTo(2f, 2f, 0f, false, true, 13.55f, 13f)
                horizontalLineTo(8.46f)
                arcToRelative(2f, 2f, 0f, false, true, -1.93f, -1.47f)
                lineTo(5.9f, 9.17f)
                lineToRelative(-0.01f, -0.03f)
                lineToRelative(-1.03f, -3.5f)
                lineToRelative(-0.1f, -0.33f)
                arcToRelative(5.2f, 5.2f, 0f, false, false, -0.32f, -0.91f)
                curveToRelative(-0.16f, -0.31f, -0.3f, -0.4f, -0.5f, -0.4f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(3.84f, 5.37f)
                lineToRelative(0.66f, 2.4f)
                arcToRelative(1f, 1f, 0f, false, false, 0.96f, 0.73f)
                horizontalLineToRelative(5.08f)
                arcToRelative(1f, 1f, 0f, false, false, 0.96f, -0.73f)
                lineTo(16f, 6f)
                horizontalLineTo(6f)
                lineToRelative(0.84f, 2.87f)
                close()
                moveTo(10f, 15.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
            }
        }.build()
        return _Cart20!!
    }

@Suppress("ObjectPropertyName")
private var _Cart20: ImageVector? = null
