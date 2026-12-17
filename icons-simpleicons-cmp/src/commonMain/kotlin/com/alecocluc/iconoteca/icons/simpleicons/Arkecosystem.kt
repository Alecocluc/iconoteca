package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Arkecosystem: ImageVector
    get() {
        if (_Arkecosystem != null) {
            return _Arkecosystem!!
        }
        _Arkecosystem = ImageVector.Builder(
            name = "Arkecosystem",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.8f, 0f)
                curveTo(0.806f, 0f, 0f, 0.805f, 0f, 1.8f)
                verticalLineToRelative(20.4f)
                curveToRelative(0f, 0.995f, 0.805f, 1.8f, 1.8f, 1.8f)
                horizontalLineToRelative(20.4f)
                curveToRelative(0.995f, 0f, 1.8f, -0.805f, 1.8f, -1.8f)
                verticalLineTo(1.8f)
                curveToRelative(0f, -0.995f, -0.805f, -1.8f, -1.8f, -1.8f)
                horizontalLineTo(1.8f)
                close()
                moveToRelative(10.223f, 4.39f)
                lineToRelative(9.29f, 15.098f)
                lineToRelative(-9.29f, -9.82f)
                lineToRelative(-9.351f, 9.82f)
                lineToRelative(9.351f, -15.097f)
                close()
                moveToRelative(0f, 7.583f)
                lineToRelative(1.633f, 1.691f)
                horizontalLineToRelative(-3.285f)
                lineToRelative(1.652f, -1.691f)
                close()
                moveTo(9.31f, 14.762f)
                horizontalLineToRelative(5.41f)
                lineToRelative(1.496f, 1.574f)
                horizontalLineTo(7.813f)
                lineToRelative(1.496f, -1.574f)
                close()
            }
        }.build()
        return _Arkecosystem!!
    }

@Suppress("ObjectPropertyName")
private var _Arkecosystem: ImageVector? = null
