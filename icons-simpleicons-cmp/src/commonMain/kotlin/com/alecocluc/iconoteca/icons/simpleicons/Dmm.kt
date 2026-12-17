package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Dmm: ImageVector
    get() {
        if (_Dmm != null) {
            return _Dmm!!
        }
        _Dmm = ImageVector.Builder(
            name = "Dmm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.525f, 0.46f)
                horizontalLineTo(0f)
                verticalLineToRelative(23.08f)
                horizontalLineToRelative(11.545f)
                curveTo(17.284f, 23.54f, 24f, 20.916f, 24f, 12f)
                reflectiveCurveTo(16.026f, 0.46f, 9.525f, 0.46f)
                close()
                moveToRelative(0.646f, 15.073f)
                verticalLineTo(8.34f)
                curveToRelative(1.746f, 0f, 4.4f, 0.079f, 4.4f, 3.582f)
                curveToRelative(0f, 3.58f, -2.553f, 3.611f, -4.4f, 3.611f)
                close()
            }
        }.build()
        return _Dmm!!
    }

@Suppress("ObjectPropertyName")
private var _Dmm: ImageVector? = null
