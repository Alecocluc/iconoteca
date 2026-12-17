package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Warp: ImageVector
    get() {
        if (_Warp != null) {
            return _Warp!!
        }
        _Warp = ImageVector.Builder(
            name = "Warp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.035f, 2.723f)
                horizontalLineToRelative(9.253f)
                arcTo(2.712f, 2.712f, 0f, false, true, 24f, 5.435f)
                verticalLineToRelative(10.529f)
                arcToRelative(2.712f, 2.712f, 0f, false, true, -2.712f, 2.713f)
                horizontalLineTo(8.047f)
                close()
                moveToRelative(-1.681f, 2.6f)
                lineTo(6.766f, 19.677f)
                horizontalLineToRelative(5.598f)
                lineToRelative(-0.399f, 1.6f)
                horizontalLineTo(2.712f)
                arcTo(2.712f, 2.712f, 0f, false, true, 0f, 18.565f)
                verticalLineTo(8.036f)
                arcToRelative(2.712f, 2.712f, 0f, false, true, 2.712f, -2.712f)
                close()
            }
        }.build()
        return _Warp!!
    }

@Suppress("ObjectPropertyName")
private var _Warp: ImageVector? = null
