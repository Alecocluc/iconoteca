package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Signpost: ImageVector
    get() {
        if (_Signpost != null) {
            return _Signpost!!
        }
        _Signpost = ImageVector.Builder(
            name = "Signpost",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 6f)
                horizontalLineToRelative(11.17f)
                lineToRelative(1f, 1f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                close()
                moveToRelative(12f, 10f)
                horizontalLineTo(6.83f)
                lineToRelative(-1f, -1f)
                lineToRelative(1f, -1f)
                horizontalLineTo(18f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 10f)
                horizontalLineToRelative(5f)
                lineToRelative(3f, -3f)
                lineToRelative(-3f, -3f)
                horizontalLineToRelative(-5f)
                verticalLineTo(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                lineToRelative(-3f, 3f)
                lineToRelative(3f, 3f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-2f)
                close()
                moveTo(6f, 6f)
                horizontalLineToRelative(11.17f)
                lineToRelative(1f, 1f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                close()
                moveToRelative(12f, 10f)
                horizontalLineTo(6.83f)
                lineToRelative(-1f, -1f)
                lineToRelative(1f, -1f)
                horizontalLineTo(18f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _Signpost!!
    }

@Suppress("ObjectPropertyName")
private var _Signpost: ImageVector? = null
