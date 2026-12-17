package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Quora: ImageVector
    get() {
        if (_Quora != null) {
            return _Quora!!
        }
        _Quora = ImageVector.Builder(
            name = "Quora",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.3799f, 0.9483f)
                arcTo(11.9628f, 11.9628f, 0f, false, true, 21.248f, 19.5397f)
                lineToRelative(2.4096f, 2.4225f)
                curveToRelative(0.7322f, 0.7362f, 0.21f, 1.9905f, -0.8272f, 1.9905f)
                lineToRelative(-10.7105f, 0.01f)
                arcToRelative(12.52f, 12.52f, 0f, false, true, -0.304f, 0f)
                horizontalLineToRelative(-0.02f)
                arcTo(11.9628f, 11.9628f, 0f, false, true, 7.3818f, 0.9503f)
                close()
                moveToRelative(7.3217f, 4.428f)
                arcToRelative(7.1717f, 7.1717f, 0f, true, false, -5.4873f, 13.2512f)
                arcToRelative(7.1717f, 7.1717f, 0f, false, false, 5.4883f, -13.2511f)
                close()
            }
        }.build()
        return _Quora!!
    }

@Suppress("ObjectPropertyName")
private var _Quora: ImageVector? = null
