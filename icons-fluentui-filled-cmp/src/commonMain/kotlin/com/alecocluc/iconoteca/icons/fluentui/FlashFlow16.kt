package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlashFlow16: ImageVector
    get() {
        if (_FlashFlow16 != null) {
            return _FlashFlow16!!
        }
        _FlashFlow16 = ImageVector.Builder(
            name = "FlashFlow16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.91f, 1.7f)
                arcToRelative(1f, 1f, 0f, false, true, 0.96f, -0.72f)
                horizontalLineToRelative(4.4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.94f, 1.35f)
                lineToRelative(-0.99f, 2.65f)
                horizontalLineToRelative(2.03f)
                curveToRelative(0.63f, 0f, 0.98f, 0.73f, 0.59f, 1.22f)
                lineToRelative(-1.27f, 1.59f)
                lineToRelative(-0.23f, -0.46f)
                arcToRelative(2.57f, 2.57f, 0f, false, false, -1.8f, -1.29f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -0.48f, 3.42f)
                lineToRelative(0.1f, 0.21f)
                lineToRelative(0.02f, 0.02f)
                lineToRelative(0.34f, 0.69f)
                lineToRelative(-3.28f, 4.12f)
                curveToRelative(-0.85f, 1.07f, -2.56f, 0.19f, -2.18f, -1.13f)
                lineToRelative(1.28f, -4.39f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.72f, -0.96f)
                lineTo(4.91f, 1.7f)
                close()
                moveToRelative(4f, 5.3f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 0.99f)
                curveToRelative(0.1f, 0f, 0.18f, 0f, 0.28f, 0.02f)
                curveToRelative(0.13f, 0.02f, 0.25f, 0.08f, 0.38f, 0.25f)
                lineToRelative(0.98f, 1.96f)
                arcToRelative(1.57f, 1.57f, 0f, false, false, 1.08f, 0.75f)
                curveToRelative(0.15f, 0.03f, 0.31f, 0.04f, 0.46f, 0.04f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -1f)
                curveToRelative(-0.1f, 0f, -0.18f, 0f, -0.28f, -0.02f)
                arcToRelative(0.57f, 0.57f, 0f, false, true, -0.38f, -0.25f)
                lineToRelative(-0.98f, -1.96f)
                arcToRelative(1.58f, 1.58f, 0f, false, false, -1.08f, -0.75f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, -0.46f, -0.04f)
                close()
                moveTo(7.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(6f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _FlashFlow16!!
    }

@Suppress("ObjectPropertyName")
private var _FlashFlow16: ImageVector? = null
