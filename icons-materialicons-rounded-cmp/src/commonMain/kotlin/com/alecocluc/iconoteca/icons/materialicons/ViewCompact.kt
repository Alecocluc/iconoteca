package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ViewCompact: ImageVector
    get() {
        if (_ViewCompact != null) {
            return _ViewCompact!!
        }
        _ViewCompact = ImageVector.Builder(
            name = "ViewCompact",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 18f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(4f)
                verticalLineTo(18f)
                close()
                moveToRelative(0f, -4.75f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(2.5f)
                close()
                moveTo(4f, 8.5f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(2.5f)
                close()
                moveTo(17.5f, 6f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(20f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2.5f)
                close()
                moveTo(13f, 8.5f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(6f)
                horizontalLineTo(13f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(4.5f, 9.5f)
                horizontalLineTo(20f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(18f)
                close()
                moveToRelative(0f, -4.75f)
                horizontalLineTo(20f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(2.5f)
                close()
                moveTo(8.5f, 18f)
                horizontalLineTo(11f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(8.5f)
                verticalLineTo(18f)
                close()
                moveToRelative(4.5f, 0f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(13f)
                verticalLineTo(18f)
                close()
                moveTo(8.5f, 8.5f)
                horizontalLineTo(11f)
                verticalLineTo(6f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(4.5f, 4.75f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(-4.5f, 0f)
                horizontalLineTo(11f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(2.5f)
                close()
            }
        }.build()
        return _ViewCompact!!
    }

@Suppress("ObjectPropertyName")
private var _ViewCompact: ImageVector? = null
