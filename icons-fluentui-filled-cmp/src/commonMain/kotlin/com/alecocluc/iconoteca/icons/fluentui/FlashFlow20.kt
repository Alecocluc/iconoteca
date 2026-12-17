package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlashFlow20: ImageVector
    get() {
        if (_FlashFlow20 != null) {
            return _FlashFlow20!!
        }
        _FlashFlow20 = ImageVector.Builder(
            name = "FlashFlow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.21f, 2f)
                curveToRelative(-0.47f, 0f, -0.89f, 0.31f, -1.02f, 0.77f)
                lineToRelative(-2.25f, 7.87f)
                curveToRelative(-0.2f, 0.68f, 0.32f, 1.36f, 1.02f, 1.36f)
                horizontalLineToRelative(1.27f)
                lineToRelative(-1.17f, 4.68f)
                curveToRelative(-0.26f, 1.05f, 1.04f, 1.78f, 1.8f, 1f)
                lineToRelative(4.81f, -4.92f)
                lineToRelative(-0.25f, -0.76f)
                horizontalLineToRelative(-0.18f)
                arcToRelative(3f, 3f, 0f, true, true, 0.59f, -3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 10.37f)
                lineToRelative(1.52f, -1.55f)
                curveToRelative(0.65f, -0.68f, 0.19f, -1.82f, -0.76f, -1.82f)
                horizontalLineToRelative(-2.56f)
                lineToRelative(1.26f, -3.6f)
                curveToRelative(0.23f, -0.69f, -0.28f, -1.4f, -1f, -1.4f)
                horizontalLineTo(7.2f)
                close()
                moveToRelative(10.72f, 13.77f)
                arcTo(2.01f, 2.01f, 0f, false, false, 19f, 14f)
                arcToRelative(2f, 2f, 0f, false, false, -3.73f, -1f)
                horizontalLineToRelative(-1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, -0.34f)
                lineToRelative(-0.55f, -1.63f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11.78f, 10f)
                horizontalLineTo(11f)
                arcToRelative(2f, 2f, 0f, true, false, -0.27f, 1f)
                horizontalLineToRelative(1.05f)
                curveToRelative(0.21f, 0f, 0.4f, 0.14f, 0.47f, 0.34f)
                lineToRelative(0.55f, 1.63f)
                verticalLineTo(13f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.42f, 1f)
                horizontalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, false, 2.93f, 1.77f)
                close()
                moveToRelative(-0.44f, -0.9f)
                arcToRelative(1f, 1f, 0f, false, true, -1.49f, -0.86f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.01f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, -0.51f, 0.87f)
                close()
                moveTo(10f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _FlashFlow20!!
    }

@Suppress("ObjectPropertyName")
private var _FlashFlow20: ImageVector? = null
