package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlipHorizontal48: ImageVector
    get() {
        if (_FlipHorizontal48 != null) {
            return _FlipHorizontal48!!
        }
        _FlipHorizontal48 = ImageVector.Builder(
            name = "FlipHorizontal48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(43.8f, 39.42f)
                curveToRelative(-0.23f, 0.36f, -0.62f, 0.58f, -1.05f, 0.58f)
                horizontalLineToRelative(-15.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.38f, -0.52f)
                lineToRelative(15.5f, 33.5f)
                curveToRelative(0.18f, 0.38f, 0.15f, 0.83f, -0.08f, 1.2f)
                close()
                moveToRelative(-15.3f, -28.5f)
                verticalLineTo(37.5f)
                horizontalLineToRelative(12.3f)
                lineTo(28.5f, 10.93f)
                close()
                moveTo(5f, 40f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, -1.43f)
                lineToRelative(16f, -34f)
                arcTo(1f, 1f, 0f, false, true, 22f, 5f)
                verticalLineToRelative(34f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _FlipHorizontal48!!
    }

@Suppress("ObjectPropertyName")
private var _FlipHorizontal48: ImageVector? = null
