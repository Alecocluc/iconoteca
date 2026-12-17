package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Zerodha: ImageVector
    get() {
        if (_Zerodha != null) {
            return _Zerodha!!
        }
        _Zerodha = ImageVector.Builder(
            name = "Zerodha",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.378f, 5.835f)
                arcTo(27.267f, 27.267f, 0f, false, true, 24f, 12.169f)
                verticalLineTo(0f)
                horizontalLineTo(13.666f)
                curveToRelative(2.486f, 1.343f, 4.763f, 3.308f, 6.712f, 5.835f)
                close()
                moveTo(5.48f, 1.297f)
                curveToRelative(-1.914f, 0f, -3.755f, 0.409f, -5.48f, 1.166f)
                verticalLineTo(24f)
                horizontalLineToRelative(22.944f)
                curveTo(22.766f, 11.44f, 15f, 1.297f, 5.48f, 1.297f)
                close()
            }
        }.build()
        return _Zerodha!!
    }

@Suppress("ObjectPropertyName")
private var _Zerodha: ImageVector? = null
