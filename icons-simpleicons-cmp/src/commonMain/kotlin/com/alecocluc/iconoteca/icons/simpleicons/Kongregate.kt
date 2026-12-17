package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kongregate: ImageVector
    get() {
        if (_Kongregate != null) {
            return _Kongregate!!
        }
        _Kongregate = ImageVector.Builder(
            name = "Kongregate",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.667f, 0f)
                arcTo(2.667f, 2.667f, 0f, false, false, 0f, 2.667f)
                verticalLineToRelative(18.666f)
                arcTo(2.667f, 2.667f, 0f, false, false, 2.667f, 24f)
                horizontalLineToRelative(18.666f)
                arcTo(2.667f, 2.667f, 0f, false, false, 24f, 21.333f)
                verticalLineTo(2.667f)
                arcTo(2.667f, 2.667f, 0f, false, false, 21.333f, 0f)
                close()
                moveTo(5.6f, 5.333f)
                horizontalLineToRelative(2.667f)
                verticalLineToRelative(5.334f)
                horizontalLineTo(13.6f)
                verticalLineToRelative(2.666f)
                horizontalLineTo(8.267f)
                verticalLineToRelative(5.334f)
                horizontalLineTo(5.6f)
                close()
                moveToRelative(8f, 8f)
                horizontalLineToRelative(1.678f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, 1.43f, 0.885f)
                lineTo(17.6f, 16f)
                horizontalLineToRelative(1.333f)
                verticalLineToRelative(2.667f)
                horizontalLineToRelative(-2.666f)
                close()
                moveToRelative(0f, -2.666f)
                lineToRelative(2.667f, -5.334f)
                horizontalLineToRelative(2.666f)
                verticalLineTo(8f)
                horizontalLineTo(17.6f)
                lineToRelative(-0.891f, 1.782f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, -1.431f, 0.885f)
                close()
            }
        }.build()
        return _Kongregate!!
    }

@Suppress("ObjectPropertyName")
private var _Kongregate: ImageVector? = null
