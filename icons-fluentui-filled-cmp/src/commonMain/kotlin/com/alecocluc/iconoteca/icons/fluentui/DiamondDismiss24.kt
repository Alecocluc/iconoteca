package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DiamondDismiss24: ImageVector
    get() {
        if (_DiamondDismiss24 != null) {
            return _DiamondDismiss24!!
        }
        _DiamondDismiss24 = ImageVector.Builder(
            name = "DiamondDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.71f, 1.96f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.6f, 0f)
                lineToRelative(7.75f, 7.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 4.6f)
                lineToRelative(-7.75f, 7.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                lineTo(1.96f, 14.3f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineToRelative(7.75f, -7.75f)
                close()
                moveToRelative(6.07f, 6.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineTo(12f, 10.94f)
                lineTo(9.28f, 8.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineTo(10.94f, 12f)
                lineToRelative(-2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineTo(12f, 13.06f)
                lineToRelative(2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(13.06f, 12f)
                lineToRelative(2.72f, -2.72f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                close()
            }
        }.build()
        return _DiamondDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondDismiss24: ImageVector? = null
