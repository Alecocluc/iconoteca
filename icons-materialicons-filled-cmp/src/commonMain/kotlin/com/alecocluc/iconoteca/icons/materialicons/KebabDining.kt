package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.KebabDining: ImageVector
    get() {
        if (_KebabDining != null) {
            return _KebabDining!!
        }
        _KebabDining = ImageVector.Builder(
            name = "KebabDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 8f)
                horizontalLineTo(11f)
                verticalLineToRelative(5f)
                horizontalLineTo(7.75f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-4f)
                horizontalLineTo(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(-1f)
                horizontalLineTo(3f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.25f)
                verticalLineTo(7f)
                horizontalLineTo(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(0.75f)
                verticalLineTo(1f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(10f, -1f)
                horizontalLineToRelative(0.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineToRelative(-0.75f)
                verticalLineTo(1f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(1f)
                horizontalLineTo(13f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(3.25f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(0.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(-1f)
                horizontalLineTo(21f)
                verticalLineTo(8f)
                horizontalLineToRelative(-3.25f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _KebabDining!!
    }

@Suppress("ObjectPropertyName")
private var _KebabDining: ImageVector? = null
