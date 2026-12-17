package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DiamondDismiss12: ImageVector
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
                moveToRelative(3.26f, 3.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(6f, 5.29f)
                lineTo(4.85f, 4.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(5.29f, 6f)
                lineTo(4.15f, 7.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(6f, 6.71f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(6.71f, 6f)
                lineToRelative(1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _DiamondDismiss12!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondDismiss12: ImageVector? = null
