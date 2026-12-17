package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DiamondDismiss28: ImageVector
    get() {
        if (_DiamondDismiss28 != null) {
            return _DiamondDismiss28!!
        }
        _DiamondDismiss28 = ImageVector.Builder(
            name = "DiamondDismiss28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.35f, 2.1f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 5.3f, 0f)
                lineToRelative(9.25f, 9.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, 5.3f)
                lineToRelative(-9.25f, 9.26f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -5.3f, 0f)
                lineTo(2.1f, 16.65f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, -5.3f)
                lineToRelative(9.25f, -9.25f)
                close()
                moveToRelative(4.24f, 1.06f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.18f, 0f)
                lineToRelative(-9.25f, 9.25f)
                curveToRelative(-0.88f, 0.88f, -0.88f, 2.3f, 0f, 3.18f)
                lineToRelative(9.25f, 9.25f)
                curveToRelative(0.88f, 0.88f, 2.3f, 0.88f, 3.18f, 0f)
                lineToRelative(9.25f, -9.25f)
                curveToRelative(0.88f, -0.88f, 0.88f, -2.3f, 0f, -3.18f)
                lineTo(15.6f, 3.16f)
                close()
                moveToRelative(1.63f, 6.56f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineTo(15.06f, 14f)
                lineToRelative(3.22f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(14f, 15.06f)
                lineToRelative(-3.22f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineTo(12.94f, 14f)
                lineToRelative(-3.22f, -3.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineTo(14f, 12.94f)
                lineToRelative(3.22f, -3.22f)
                close()
            }
        }.build()
        return _DiamondDismiss28!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondDismiss28: ImageVector? = null
