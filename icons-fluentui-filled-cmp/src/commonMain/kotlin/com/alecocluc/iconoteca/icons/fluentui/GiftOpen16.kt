package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GiftOpen16: ImageVector
    get() {
        if (_GiftOpen16 != null) {
            return _GiftOpen16!!
        }
        _GiftOpen16 = ImageVector.Builder(
            name = "GiftOpen16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(7f, 3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                curveTo(7.33f, 7.5f, 8f, 6.83f, 8f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                curveTo(5.5f, 4.67f, 6.17f, 4f, 7f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                arcTo(3.5f, 3.5f, 0f, false, false, 10f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
                moveTo(3.85f, 8f)
                horizontalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, false, 0.37f, 0.21f)
                arcTo(1.5f, 1.5f, 0f, false, false, 6.5f, 10.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 10.53f, 8f)
                horizontalLineToRelative(0.62f)
                arcToRelative(2f, 2f, 0f, false, true, 0.89f, 0.21f)
                lineToRelative(1.68f, 0.84f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.44f, 0.9f)
                lineTo(12f, 9.3f)
                verticalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(9.3f)
                lineToRelative(-1.28f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.44f, -0.9f)
                lineToRelative(1.68f, -0.84f)
                arcToRelative(2f, 2f, 0f, false, true, 0.9f, -0.21f)
                close()
                moveTo(14f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(14f)
                verticalLineToRelative(-0.5f)
                close()
            }
        }.build()
        return _GiftOpen16!!
    }

@Suppress("ObjectPropertyName")
private var _GiftOpen16: ImageVector? = null
