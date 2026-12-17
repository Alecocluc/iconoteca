package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Qlty: ImageVector
    get() {
        if (_Qlty != null) {
            return _Qlty!!
        }
        _Qlty = ImageVector.Builder(
            name = "Qlty",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.453f, 20.437f)
                horizontalLineToRelative(10.204f)
                verticalLineTo(24f)
                horizontalLineTo(12.453f)
                close()
                moveToRelative(2.456f, -0.8f)
                lineToRelative(8.868f, -9.812f)
                lineTo(14.897f, 0f)
                lineToRelative(-2.444f, 2.7f)
                lineToRelative(6.437f, 7.125f)
                lineToRelative(-6.437f, 7.124f)
                close()
                moveTo(9.102f, 0f)
                lineTo(0.223f, 9.825f)
                lineToRelative(8.868f, 9.814f)
                lineToRelative(2.456f, -2.69f)
                lineTo(5.11f, 9.825f)
                lineTo(11.55f, 2.7f)
                close()
            }
        }.build()
        return _Qlty!!
    }

@Suppress("ObjectPropertyName")
private var _Qlty: ImageVector? = null
