package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.Forward: ImageVector
    get() {
        if (_Forward != null) {
            return _Forward!!
        }
        _Forward = ImageVector.Builder(
            name = "Forward",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.77f, 12.11f)
                lineToRelative(4.012f, -2.953f)
                arcToRelative(0.647f, 0.647f, 0f, false, false, 0f, -1.114f)
                lineTo(9.771f, 5.09f)
                arcToRelative(0.644f, 0.644f, 0f, false, false, -0.971f, 0.557f)
                verticalLineTo(6.65f)
                horizontalLineTo(2f)
                verticalLineToRelative(3.9f)
                horizontalLineToRelative(6.8f)
                verticalLineToRelative(1.003f)
                curveToRelative(0f, 0.505f, 0.545f, 0.808f, 0.97f, 0.557f)
            }
        }.build()
        return _Forward!!
    }

@Suppress("ObjectPropertyName")
private var _Forward: ImageVector? = null
