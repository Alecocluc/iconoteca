package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ViewCompact: ImageVector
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
                moveTo(2f, 4f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                verticalLineTo(4f)
                horizontalLineTo(2f)
                close()
                moveToRelative(4.5f, 14f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(18f)
                close()
                moveToRelative(0f, -4.75f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(0f, -4.75f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(2.5f)
                close()
                moveTo(11f, 18f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(11f)
                verticalLineTo(18f)
                close()
                moveToRelative(0f, -4.75f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(0f, -4.75f)
                horizontalLineTo(8.5f)
                verticalLineTo(6f)
                horizontalLineTo(11f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(4.5f, 9.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(18f)
                close()
                moveToRelative(0f, -4.75f)
                horizontalLineTo(13f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(0f, -4.75f)
                horizontalLineTo(13f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(2.5f)
                close()
                moveTo(20f, 18f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(20f)
                verticalLineTo(18f)
                close()
                moveToRelative(0f, -4.75f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(20f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(0f, -4.75f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(6f)
                horizontalLineTo(20f)
                verticalLineToRelative(2.5f)
                close()
            }
        }.build()
        return _ViewCompact!!
    }

@Suppress("ObjectPropertyName")
private var _ViewCompact: ImageVector? = null
