package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FormatListNumberedRtl: ImageVector
    get() {
        if (_FormatListNumberedRtl != null) {
            return _FormatListNumberedRtl!!
        }
        _FormatListNumberedRtl = ImageVector.Builder(
            name = "FormatListNumberedRtl",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 11f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(16f, 6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineToRelative(1.8f)
                lineTo(18f, 13.1f)
                verticalLineToRelative(0.9f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-1.8f)
                lineToRelative(1.8f, -2.1f)
                verticalLineTo(10f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(2f, -3f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(3f)
                close()
                moveTo(2f, 17f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveTo(2f, 5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
            }
        }.build()
        return _FormatListNumberedRtl!!
    }

@Suppress("ObjectPropertyName")
private var _FormatListNumberedRtl: ImageVector? = null
