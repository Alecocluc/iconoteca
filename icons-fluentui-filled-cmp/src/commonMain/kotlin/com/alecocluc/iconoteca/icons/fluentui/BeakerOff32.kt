package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BeakerOff32: ImageVector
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
                lineTo(9.7f, 18f)
                horizontalLineToRelative(6.89f)
                lineToRelative(2f, 2f)
                horizontalLineTo(8.32f)
                lineToRelative(-2.74f, 3.96f)
                arcTo(3.21f, 3.21f, 0f, false, false, 8.22f, 29f)
                horizontalLineToRelative(15.56f)
                curveToRelative(1.08f, 0f, 1.98f, -0.5f, 2.55f, -1.26f)
                close()
                moveTo(21.53f, 18f)
                lineTo(12f, 8.46f)
                verticalLineTo(5f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(8.44f)
                arcToRelative(4f, 4f, 0f, false, false, 0.7f, 2.27f)
                lineTo(22.3f, 18f)
                horizontalLineToRelative(-0.76f)
                close()
            }
        }.build()
        return _BeakerOff32!!
    }

@Suppress("ObjectPropertyName")
private var _BeakerOff32: ImageVector? = null
