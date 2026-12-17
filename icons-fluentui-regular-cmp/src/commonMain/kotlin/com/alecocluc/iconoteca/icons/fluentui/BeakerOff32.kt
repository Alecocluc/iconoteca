package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BeakerOff32: ImageVector
    get() {
        if (_BeakerOff32 != null) {
            return _BeakerOff32!!
        }
        _BeakerOff32 = ImageVector.Builder(
            name = "BeakerOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(26.33f, 27.74f)
                lineToRelative(1.96f, 1.97f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                lineToRelative(9.7f, 9.7f)
                verticalLineToRelative(0.03f)
                arcToRelative(4f, 4f, 0f, false, true, -0.7f, 2.27f)
                lineToRelative(-5.71f, 8.25f)
                arcTo(3.21f, 3.21f, 0f, false, false, 8.22f, 29f)
                horizontalLineToRelative(15.56f)
                curveToRelative(1.08f, 0f, 1.98f, -0.5f, 2.55f, -1.26f)
                close()
                moveToRelative(-1.45f, -1.45f)
                curveToRelative(-0.19f, 0.4f, -0.59f, 0.71f, -1.1f, 0.71f)
                horizontalLineTo(8.22f)
                curveToRelative(-0.98f, 0f, -1.55f, -1.1f, -1f, -1.9f)
                lineToRelative(3.55f, -5.13f)
                arcTo(1f, 1f, 0f, false, false, 11f, 20f)
                horizontalLineToRelative(7.59f)
                lineToRelative(6.29f, 6.3f)
                close()
                moveTo(16.58f, 18f)
                horizontalLineToRelative(-4.44f)
                lineToRelative(0.8f, -1.15f)
                arcToRelative(6f, 6f, 0f, false, false, 0.8f, -1.7f)
                lineTo(16.6f, 18f)
                close()
                moveTo(18f, 13.44f)
                arcToRelative(6f, 6f, 0f, false, false, 0.1f, 1.13f)
                lineTo(24f, 20.45f)
                lineTo(20.7f, 15.7f)
                arcToRelative(4f, 4f, 0f, false, true, -0.71f, -2.27f)
                verticalLineTo(5f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(3.46f)
                lineToRelative(2f, 2f)
                verticalLineTo(5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(8.44f)
                close()
            }
        }.build()
        return _BeakerOff32!!
    }

@Suppress("ObjectPropertyName")
private var _BeakerOff32: ImageVector? = null
