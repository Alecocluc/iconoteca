package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ReadMore: ImageVector
    get() {
        if (_ReadMore != null) {
            return _ReadMore!!
        }
        _ReadMore = ImageVector.Builder(
            name = "ReadMore",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 7f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(0f, 8f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(3f, -4f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-3f, 1f)
                lineTo(8f, 7f)
                verticalLineToRelative(4f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _ReadMore!!
    }

@Suppress("ObjectPropertyName")
private var _ReadMore: ImageVector? = null
