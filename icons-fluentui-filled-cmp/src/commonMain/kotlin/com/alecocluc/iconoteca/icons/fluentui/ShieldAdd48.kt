package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldAdd48: ImageVector
    get() {
        if (_ShieldAdd48 != null) {
            return _ShieldAdd48!!
        }
        _ShieldAdd48 = ImageVector.Builder(
            name = "ShieldAdd48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.86f, 4.35f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.73f, 0f)
                curveToRelative(-2.75f, 2.64f, -6.68f, 4.08f, -10.03f, 4.84f)
                arcToRelative(35.66f, 35.66f, 0f, false, true, -5.88f, 0.81f)
                curveToRelative(-0.68f, 0.02f, -1.22f, 0.57f, -1.22f, 1.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 4.84f, 1.24f, 9.66f, 4.1f, 13.77f)
                curveToRelative(2.86f, 4.13f, 7.29f, 7.47f, 13.53f, 9.42f)
                curveToRelative(0.24f, 0.08f, 0.5f, 0.08f, 0.74f, 0f)
                lineToRelative(0.92f, -0.3f)
                arcToRelative(13f, 13f, 0f, false, true, 16.55f, -19.7f)
                curveToRelative(0.1f, -0.98f, 0.16f, -1.96f, 0.16f, -2.94f)
                verticalLineToRelative(-9.75f)
                arcTo(1.25f, 1.25f, 0f, false, false, 40.68f, 10f)
                arcToRelative(17.66f, 17.66f, 0f, false, true, -1.58f, -0.12f)
                curveToRelative(-1.06f, -0.11f, -2.54f, -0.32f, -4.2f, -0.7f)
                curveToRelative(-3.35f, -0.75f, -7.28f, -2.19f, -10.04f, -4.83f)
                close()
                moveTo(46f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-10f, -7f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _ShieldAdd48!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldAdd48: ImageVector? = null
