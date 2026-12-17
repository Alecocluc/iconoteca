package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Hevc: ImageVector
    get() {
        if (_Hevc != null) {
            return _Hevc!!
        }
        _Hevc = ImageVector.Builder(
            name = "Hevc",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 11f)
                horizontalLineToRelative(-1f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(1f)
                verticalLineTo(15f)
                horizontalLineTo(7f)
                verticalLineTo(9f)
                horizontalLineTo(5.5f)
                close()
                moveTo(21f, 11f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(21f)
                close()
                moveToRelative(-6.75f, 2.5f)
                lineTo(13.5f, 9f)
                horizontalLineTo(12f)
                lineToRelative(1f, 6f)
                horizontalLineToRelative(2.5f)
                lineToRelative(1f, -6f)
                horizontalLineTo(15f)
                close()
                moveTo(8f, 9f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                verticalLineTo(11f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-0.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _Hevc!!
    }

@Suppress("ObjectPropertyName")
private var _Hevc: ImageVector? = null
