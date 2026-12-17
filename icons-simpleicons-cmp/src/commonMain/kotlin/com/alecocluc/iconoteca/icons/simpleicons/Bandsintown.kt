package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bandsintown: ImageVector
    get() {
        if (_Bandsintown != null) {
            return _Bandsintown!!
        }
        _Bandsintown = ImageVector.Builder(
            name = "Bandsintown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.399f, 12.8f)
                verticalLineToRelative(4.8f)
                horizontalLineTo(19.2f)
                verticalLineToRelative(1.6f)
                horizontalLineTo(4.799f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(12.8f)
                horizontalLineTo(6.399f)
                close()
                moveToRelative(4.801f, -8f)
                horizontalLineTo(6.399f)
                verticalLineToRelative(6.4f)
                horizontalLineTo(11.2f)
                verticalLineTo(4.8f)
                close()
                moveToRelative(6.4f, 0f)
                horizontalLineToRelative(-4.8f)
                verticalLineToRelative(6.4f)
                horizontalLineToRelative(4.8f)
                verticalLineTo(4.8f)
                close()
                moveTo(24f, 0f)
                horizontalLineToRelative(-4.8f)
                verticalLineToRelative(11.2f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                close()
            }
        }.build()
        return _Bandsintown!!
    }

@Suppress("ObjectPropertyName")
private var _Bandsintown: ImageVector? = null
