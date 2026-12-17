package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Brex: ImageVector
    get() {
        if (_Brex != null) {
            return _Brex!!
        }
        _Brex = ImageVector.Builder(
            name = "Brex",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.69f, 2.319f)
                arcToRelative(3.868f, 3.868f, 0f, false, false, -3.108f, 1.547f)
                lineToRelative(-0.759f, 1.007f)
                arcToRelative(1.658f, 1.658f, 0f, false, true, -1.313f, 0.656f)
                horizontalLineTo(0f)
                verticalLineTo(21.68f)
                horizontalLineToRelative(5.296f)
                arcToRelative(3.87f, 3.87f, 0f, false, false, 3.108f, -1.547f)
                lineToRelative(0.759f, -1.006f)
                arcToRelative(1.656f, 1.656f, 0f, false, true, 1.313f, -0.657f)
                horizontalLineTo(24f)
                verticalLineTo(2.319f)
                horizontalLineToRelative(-5.31f)
                close()
                moveToRelative(1.108f, 11.949f)
                horizontalLineToRelative(-5.66f)
                arcToRelative(3.87f, 3.87f, 0f, false, false, -3.108f, 1.547f)
                lineToRelative(-0.759f, 1.007f)
                arcToRelative(1.658f, 1.658f, 0f, false, true, -1.313f, 0.656f)
                horizontalLineTo(4.202f)
                verticalLineTo(9.731f)
                horizontalLineToRelative(5.661f)
                arcToRelative(3.868f, 3.868f, 0f, false, false, 3.107f, -1.547f)
                lineToRelative(0.759f, -1.006f)
                arcToRelative(1.658f, 1.658f, 0f, false, true, 1.313f, -0.657f)
                horizontalLineToRelative(4.771f)
                lineToRelative(-0.015f, 7.747f)
                close()
            }
        }.build()
        return _Brex!!
    }

@Suppress("ObjectPropertyName")
private var _Brex: ImageVector? = null
