package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Payment48: ImageVector
    get() {
        if (_Payment48 != null) {
            return _Payment48!!
        }
        _Payment48 = ImageVector.Builder(
            name = "Payment48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 15.25f)
                curveTo(4f, 11.8f, 6.8f, 9f, 10.25f, 9f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 9f, 44f, 11.8f, 44f, 15.25f)
                verticalLineToRelative(17.5f)
                curveTo(44f, 36.2f, 41.2f, 39f, 37.75f, 39f)
                horizontalLineToRelative(-27.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 32.75f)
                verticalLineToRelative(-17.5f)
                close()
                moveToRelative(6.25f, -3.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(3.25f)
                horizontalLineToRelative(35f)
                verticalLineToRelative(-3.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-27.5f)
                close()
                moveTo(6.5f, 32.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineTo(21f)
                horizontalLineToRelative(-35f)
                verticalLineToRelative(11.75f)
                close()
                moveToRelative(24.75f, -3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _Payment48!!
    }

@Suppress("ObjectPropertyName")
private var _Payment48: ImageVector? = null
