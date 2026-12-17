package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Virustotal: ImageVector
    get() {
        if (_Virustotal != null) {
            return _Virustotal!!
        }
        _Virustotal = ImageVector.Builder(
            name = "Virustotal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.87f, 12f)
                lineTo(0f, 22.68f)
                horizontalLineToRelative(24f)
                verticalLineTo(1.32f)
                horizontalLineTo(0f)
                close()
                moveToRelative(10.73f, 8.52f)
                horizontalLineTo(5.28f)
                lineToRelative(8.637f, -8.448f)
                lineTo(5.28f, 3.48f)
                horizontalLineTo(21.6f)
                close()
            }
        }.build()
        return _Virustotal!!
    }

@Suppress("ObjectPropertyName")
private var _Virustotal: ImageVector? = null
