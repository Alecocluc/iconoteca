package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Guangzhoumetro: ImageVector
    get() {
        if (_Guangzhoumetro != null) {
            return _Guangzhoumetro!!
        }
        _Guangzhoumetro = ImageVector.Builder(
            name = "Guangzhoumetro",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.433f, 12.329f)
                arcTo(16.188f, 16.188f, 0f, false, true, 22.118f, 0.009f)
                lineTo(17.684f, 0f)
                arcToRelative(16.2f, 16.2f, 0f, false, false, -4.776f, 11.374f)
                verticalLineTo(24f)
                horizontalLineToRelative(3.525f)
                close()
                moveToRelative(-8.869f, 0f)
                arcTo(16.174f, 16.174f, 0f, false, false, 1.882f, 0.009f)
                lineTo(6.319f, 0f)
                arcToRelative(16.238f, 16.238f, 0f, false, true, 4.773f, 11.374f)
                verticalLineTo(24f)
                horizontalLineTo(7.564f)
                close()
            }
        }.build()
        return _Guangzhoumetro!!
    }

@Suppress("ObjectPropertyName")
private var _Guangzhoumetro: ImageVector? = null
