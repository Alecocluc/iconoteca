package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Open48: ImageVector
    get() {
        if (_Open48 != null) {
            return _Open48!!
        }
        _Open48 = ImageVector.Builder(
            name = "Open48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41.45f, 6.34f)
                curveToRelative(0.34f, 0.27f, 0.55f, 0.7f, 0.55f, 1.16f)
                verticalLineToRelative(12f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-8.38f)
                lineToRelative(-9.44f, 9.44f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.12f, -2.12f)
                lineTo(36.88f, 9f)
                horizontalLineTo(28.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(11.98f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.97f, 0.34f)
                close()
                moveTo(12.5f, 9f)
                arcTo(3.5f, 3.5f, 0f, false, false, 9f, 12.5f)
                verticalLineToRelative(23f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                horizontalLineToRelative(23f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-8f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -6.5f, 6.5f)
                horizontalLineToRelative(-23f)
                arcTo(6.5f, 6.5f, 0f, false, true, 6f, 35.5f)
                verticalLineToRelative(-23f)
                arcTo(6.5f, 6.5f, 0f, false, true, 12.5f, 6f)
                horizontalLineToRelative(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-8f)
                close()
            }
        }.build()
        return _Open48!!
    }

@Suppress("ObjectPropertyName")
private var _Open48: ImageVector? = null
