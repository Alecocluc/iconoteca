package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Thurgauerkantonalbank: ImageVector
    get() {
        if (_Thurgauerkantonalbank != null) {
            return _Thurgauerkantonalbank!!
        }
        _Thurgauerkantonalbank = ImageVector.Builder(
            name = "Thurgauerkantonalbank",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.872f, 2.262f)
                horizontalLineTo(10.775f)
                lineToRelative(-6.14f, 9.743f)
                lineToRelative(6.14f, 9.771f)
                horizontalLineToRelative(11.097f)
                lineToRelative(-6.135f, -9.77f)
                lineToRelative(6.135f, -9.744f)
                close()
                moveTo(0f, 0.297f)
                verticalLineToRelative(23.406f)
                horizontalLineToRelative(24f)
                verticalLineTo(0.297f)
                horizontalLineTo(0f)
                close()
                moveToRelative(23.057f, 22.486f)
                lineTo(0.943f, 22.778f)
                verticalLineTo(1.228f)
                horizontalLineToRelative(22.109f)
                lineToRelative(0.005f, 21.555f)
                close()
            }
        }.build()
        return _Thurgauerkantonalbank!!
    }

@Suppress("ObjectPropertyName")
private var _Thurgauerkantonalbank: ImageVector? = null
