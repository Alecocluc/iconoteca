package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DiamondDismiss48: ImageVector
    get() {
        if (_DiamondDismiss48 != null) {
            return _DiamondDismiss48!!
        }
        _DiamondDismiss48 = ImageVector.Builder(
            name = "DiamondDismiss48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.58f, 4.83f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 8.84f, 0f)
                lineToRelative(14.76f, 14.75f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 0f, 8.84f)
                lineTo(28.42f, 43.17f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -8.84f, 0f)
                lineTo(4.83f, 28.42f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 0f, -8.84f)
                lineTo(19.58f, 4.83f)
                close()
                moveToRelative(12.06f, 11.54f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.77f, 0f)
                lineTo(24f, 22.23f)
                lineToRelative(-5.86f, -5.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.77f, 1.76f)
                lineTo(22.23f, 24f)
                lineToRelative(-5.86f, 5.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.77f, 1.76f)
                lineTo(24f, 25.77f)
                lineToRelative(5.87f, 5.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.77f, -1.76f)
                lineTo(25.77f, 24f)
                lineToRelative(5.87f, -5.87f)
                curveToRelative(0.48f, -0.48f, 0.48f, -1.28f, 0f, -1.76f)
                close()
            }
        }.build()
        return _DiamondDismiss48!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondDismiss48: ImageVector? = null
