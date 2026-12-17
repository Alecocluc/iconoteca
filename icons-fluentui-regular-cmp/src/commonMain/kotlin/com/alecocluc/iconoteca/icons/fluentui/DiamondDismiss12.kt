package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DiamondDismiss12: ImageVector
    get() {
        if (_DiamondDismiss12 != null) {
            return _DiamondDismiss12!!
        }
        _DiamondDismiss12 = ImageVector.Builder(
            name = "DiamondDismiss12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.59f, 1.09f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 0f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.82f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(2f, 2f, 0f, false, true, -2.82f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineToRelative(3.5f, -3.5f)
                close()
                moveToRelative(2.12f, 0.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineTo(1.8f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.42f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 0f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineTo(6.7f, 1.8f)
                close()
                moveToRelative(0.44f, 2.36f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(6.71f, 6f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(6f, 6.71f)
                lineTo(4.85f, 7.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(5.29f, 6f)
                lineTo(4.15f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(6f, 5.29f)
                lineToRelative(1.15f, -1.14f)
                close()
            }
        }.build()
        return _DiamondDismiss12!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondDismiss12: ImageVector? = null
