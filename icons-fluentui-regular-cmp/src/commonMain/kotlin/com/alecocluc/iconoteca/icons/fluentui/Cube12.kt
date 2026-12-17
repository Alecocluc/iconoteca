package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cube12: ImageVector
    get() {
        if (_Cube12 != null) {
            return _Cube12!!
        }
        _Cube12 = ImageVector.Builder(
            name = "Cube12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.82f, 2.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, 0f)
                lineToRelative(3.5f, 1.38f)
                curveToRelative(0.2f, 0.07f, 0.32f, 0.26f, 0.32f, 0.46f)
                verticalLineToRelative(4.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0.47f)
                lineToRelative(-3.5f, 1.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.36f, 0f)
                lineToRelative(-3.5f, -1.38f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 8.11f)
                verticalLineTo(3.88f)
                curveToRelative(0f, -0.2f, 0.13f, -0.39f, 0.32f, -0.46f)
                lineToRelative(3.5f, -1.38f)
                close()
                moveToRelative(0.73f, -0.93f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.1f, 0f)
                lineToRelative(-3.5f, 1.38f)
                arcTo(1.5f, 1.5f, 0f, false, false, 1f, 3.89f)
                verticalLineTo(8.1f)
                curveToRelative(0f, 0.62f, 0.38f, 1.17f, 0.95f, 1.4f)
                lineToRelative(3.5f, 1.38f)
                curveToRelative(0.35f, 0.14f, 0.75f, 0.14f, 1.1f, 0f)
                lineToRelative(3.5f, -1.38f)
                curveToRelative(0.57f, -0.23f, 0.95f, -0.78f, 0.95f, -1.4f)
                verticalLineTo(3.88f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.95f, -1.4f)
                lineToRelative(-3.5f, -1.37f)
                close()
                moveTo(3.7f, 4.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.38f, 0.92f)
                lineToRelative(2.19f, 0.88f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(5.84f)
                lineToRelative(2.19f, -0.88f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.38f, -0.92f)
                lineTo(6f, 4.96f)
                lineToRelative(-2.31f, -0.92f)
                close()
            }
        }.build()
        return _Cube12!!
    }

@Suppress("ObjectPropertyName")
private var _Cube12: ImageVector? = null
